package com.luo.springboot_lms.service.impl;

import com.luo.springboot_lms.entity.Reader;
import com.luo.springboot_lms.mapper.ReaderMapper;
import com.luo.springboot_lms.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;

@Service
public class ReaderServiceImpl implements ReaderService {

    @Autowired
    private ReaderMapper readerMapper;

    @Override
    public Integer addReader(Reader reader) {
        if (!StringUtils.hasText(reader.getName())) {
            throw new RuntimeException("读者姓名不能为空");
        }
        readerMapper.insertReader(reader);
        return reader.getReaderId();
    }

    @Override
    public boolean deleteReader(Integer readerId) {
        return readerMapper.deleteReaderById(readerId) > 0;
    }

    @Override
    public Reader getReaderById(Integer readerId) {
        return readerMapper.selectReaderById(readerId);
    }

}