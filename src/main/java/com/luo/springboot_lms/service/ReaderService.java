package com.luo.springboot_lms.service;

import com.luo.springboot_lms.entity.Reader;


public interface ReaderService {
    Integer addReader(Reader reader);
    boolean deleteReader(Integer readerId);
    Reader getReaderById(Integer readerId);

}