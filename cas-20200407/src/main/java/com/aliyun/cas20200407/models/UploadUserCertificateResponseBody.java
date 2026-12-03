// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class UploadUserCertificateResponseBody extends TeaModel {
    /**
     * <p>The certificate ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("CertId")
    public Long certId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>BDB81BA2-E1F5-4D08-A2DD-4BE2BF44C90E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The instance ID of the certificate to be operated on.</p>
     * 
     * <strong>example:</strong>
     * <p>cas-upload-xki1d0</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>The primary key of the upload instance.</p>
     * 
     * <strong>example:</strong>
     * <p>888</p>
     */
    @NameInMap("UploadInstanceId")
    public Long uploadInstanceId;

    /**
     * <p>The identifier of the upload instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cas-upload-566ecc695fe349829e29</p>
     */
    @NameInMap("UploadInstanceInstanceId")
    public String uploadInstanceInstanceId;

    public static UploadUserCertificateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UploadUserCertificateResponseBody self = new UploadUserCertificateResponseBody();
        return TeaModel.build(map, self);
    }

    public UploadUserCertificateResponseBody setCertId(Long certId) {
        this.certId = certId;
        return this;
    }
    public Long getCertId() {
        return this.certId;
    }

    public UploadUserCertificateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UploadUserCertificateResponseBody setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public UploadUserCertificateResponseBody setUploadInstanceId(Long uploadInstanceId) {
        this.uploadInstanceId = uploadInstanceId;
        return this;
    }
    public Long getUploadInstanceId() {
        return this.uploadInstanceId;
    }

    public UploadUserCertificateResponseBody setUploadInstanceInstanceId(String uploadInstanceInstanceId) {
        this.uploadInstanceInstanceId = uploadInstanceInstanceId;
        return this;
    }
    public String getUploadInstanceInstanceId() {
        return this.uploadInstanceInstanceId;
    }

}
