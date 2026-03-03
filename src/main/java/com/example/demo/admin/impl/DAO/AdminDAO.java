package com.example.demo.admin.impl.DAO;

import com.example.demo.Entity.Admin;

import java.util.List;


public interface AdminDAO  {
  Admin save(Admin admin);
  List<Admin> getAllAdmins();

}
