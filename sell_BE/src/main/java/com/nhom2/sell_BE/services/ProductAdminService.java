package com.nhom2.sell_BE.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.nhom2.sell_BE.payload.request.thiennt.ProductAdminRequest;
import com.nhom2.sell_BE.payload.request.thiennt.RequestUpdateUser;
import com.nhom2.sell_BE.payload.response.lnguyen.ProductResponse;

@Service
public interface ProductAdminService {

  public ResponseEntity<Object> getAllProductAdmin();

  public ResponseEntity<Object> CreateProductAdmin(MultipartFile file, ProductAdminRequest request)throws Exception;

  public ResponseEntity<Object> deleteProductAdmin(String id);

  public ResponseEntity<Object> updateProductAdmin(String id,
      ProductAdminRequest productAdminRequest, MultipartFile file);

   ProductResponse getProductById(String id);

   // public ResponseEntity<Object> updateProductAdmin(String id, RequestUpdateUser request);

}
