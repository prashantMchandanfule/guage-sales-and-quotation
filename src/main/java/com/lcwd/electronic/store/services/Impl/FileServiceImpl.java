package com.lcwd.electronic.store.services.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lcwd.electronic.store.exceptions.BadApiRequest;
import com.lcwd.electronic.store.services.FileService;

@Service
public class FileServiceImpl implements FileService {

    private Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);
    
    @Override
    public String uploadFile(String path, MultipartFile file) {
    String fileName=file.getOriginalFilename();
    logger.info("File name : {} ",fileName);
    String newfileName=fileName+UUID.randomUUID().toString();
    String extension=fileName.substring(fileName.lastIndexOf("."));
    String finalName=newfileName+extension;
    logger.info("File extension : {} ",extension);
    
    if(extension.equalsIgnoreCase(".png") || extension.equalsIgnoreCase(".jpg") || extension.equalsIgnoreCase(".jpeg"))
    {
        logger.info("File is valid");
        //file upload code
        File folder=new File(path);
        if(!folder.exists())
        {
            //create the folder
            folder.mkdirs();
        }

        //upload
        try {
            Files.copy(file.getInputStream(), Paths.get(path + File.separator + finalName));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }


        return finalName;
    }
    else
    {
        throw new BadApiRequest("File with this "+extension+" not allowed");
    }

}

    @Override
    public InputStream getResource(String path, String fileName) throws FileNotFoundException {
    String fullPath = path + File.separator + fileName;
    return new FileInputStream(fullPath);
}

    
}
