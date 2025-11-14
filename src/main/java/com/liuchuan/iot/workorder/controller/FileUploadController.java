package com.liuchuan.iot.workorder.controller;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson2.JSON;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.liuchuan.iot.workorder.pojo.entity.WorkorderFiles;
import com.liuchuan.iot.workorder.service.FileService;
import com.liuchuan.iot.workorder.service.IWorkorderFilesService;

import com.liuchuan.iot.workorder.service.IdService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.commons.io.FilenameUtils;
import org.springblade.core.boot.ctrl.BladeController;
import org.springblade.core.secure.BladeUser;
import org.springblade.core.secure.utils.AuthUtil;
import org.springblade.core.tool.api.R;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("common")
@Tag(name = "上传文件", description = "上传文件接口")
public class FileUploadController extends BladeController {

	private final IdService idService;
	private final FileService fileService;
	private final IWorkorderFilesService workorderFilesService;

	@Value("${file.staticAccessPath}")
	private String staticAccessPath;
	@Value("${file.uploadFolder}")
	private String uploadFolder;
	@Value("${file.accessPath}")
	private String accessPath;


	@GetMapping("/download")
	@ResponseBody
	public ResponseEntity<Resource> downloadFile(String filepath) {
		String filename = uploadFolder+filepath;
		Resource resource = fileService.loadFileAsResource(filename);

		return ResponseEntity.ok()
			.header(HttpHeaders.CONTENT_DISPOSITION,
				"attachment; filename=\"" + resource.getFilename() + "\"")
			.body(resource);
	}


	@PostMapping("/uploadFile")
	public R upload(@RequestParam("file") MultipartFile file, @RequestParam(value = "param", required = false) String param){

		String path="temp";
		String devid="";
		String filetype="";
		String orderid="";
		if(null!=param&&!"".equals(param)){
			Map paramMap= JSON.parseObject(param);
			if(null!=paramMap&&null!=paramMap.get("path")&&!"".equals(paramMap.get("path"))){
				path=paramMap.get("path").toString();
			}
			if(null!=paramMap&&null!=paramMap.get("devId")&&!"".equals(paramMap.get("projid"))){
				devid=paramMap.get("devId").toString();
			}
			if(null!=paramMap&&null!=paramMap.get("filetype")&&!"".equals(paramMap.get("filetype"))){
				filetype=paramMap.get("filetype").toString();
			}
			if(null!=paramMap&&null!=paramMap.get("orderId")&&!"".equals(paramMap.get("projid"))){
				orderid=paramMap.get("orderId").toString();
			}
		}


		//使用UUID生成唯一标识
		String randomNumber = UUID.randomUUID().toString().replace("-", "");
		//创建一个唯一标识作为评论的主键以及队伍的一个字段，方便用来保存数据将队伍与队伍描述建立起关系
		//获取文件的原始名
		String oldFilename = file.getOriginalFilename();
		long fileSize = file.getSize();
		//使用FilenameUtils获得文件的后缀(先导依赖Commons-fileUpload)
		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
		//生成新的文件名(队伍名+随机数+后缀名)
		String newFileName = randomNumber + "." + extension;
		//使用ResourceUtils类路径再获取文件保存的路径
		Integer year= DateUtil.year(new Date());
		String dir=uploadFolder+path;
		/*Path uploadFolder = Paths.get(dir).toAbsolutePath().normalize();

		try {
			Files.createDirectories(uploadFolder);
		} catch (Exception ex) {
			throw new RuntimeException("无法创建文件存储目录", ex);
		}
*/

		File dateDir = new File(dir);
		if (!dateDir.exists()) {
			//判断目录是否存在，不存在则直接创建
			dateDir.mkdirs();
		}
		try {
			file.transferTo(new File(dir, newFileName));
		} catch (IOException e) {
			e.printStackTrace();
			return R.fail("上传失败");
		}
		//上传完毕，存入数据库中的地址为："/api/file/" +
		String invented_address=accessPath+path+"/"+ newFileName;
		HashMap rs=new HashMap();
		rs.put("url", invented_address);
		rs.put("name", oldFilename);


		//保存到数据库
		if(!"".equals(devid)){
			//BladeUser user= AuthUtil.getUser();
			WorkorderFiles projfile=new WorkorderFiles();
			Long fid=idService.generateId();
			rs.put("fileid", fid);
			projfile.setId(fid);

			projfile.setFilename(oldFilename);

			String pathstr=path+"/"+newFileName;
			projfile.setFilepath(pathstr);
			projfile.setDevId(devid);
			projfile.setOrderId(orderid);
			projfile.setCreateTime(LocalDateTime.now());
			workorderFilesService.save(projfile);

		}


		return R.data(rs);

	}

	/**
	 * 项目上传文件删除
	 */
	@PostMapping("/remove")
	@ApiOperationSupport(order = 7)
	@Operation(summary = "删除文件", description  = "删除文件")
	public R remove(@Parameter(name = "文件路径及文件名", required = true) @RequestParam String filepath) {
		Boolean rs=false;
		if(null!=filepath&&!"".equals(filepath)){
			String dir=uploadFolder+filepath;
			File file = new File(dir);
			if(file.exists()){
				file.delete();
				rs=true;
			}
		}

		return R.status(rs);
	}

}
