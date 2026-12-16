// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ImportCertificateAdvanceRequest extends TeaModel {
    /**
     * <p>The OSS object URL in the HTTP request. When you use the SDK for Java to import a local certificate, pass the file stream to <code>ImportCertificateAdvanceRequest.setCertificateFileObject</code> and then call <code>importCertificateAdvance</code>. The SDK applies for an upload location, uploads the certificate to the OSS location specified by the platform, and automatically populates <code>CertificateFile</code>. You do not need to prepare a bucket or a public URL. The following example value shows only the format of the object URL after the upload.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-upload-bucket.oss-cn-shanghai.aliyuncs.com/certificate_01">https://example-upload-bucket.oss-cn-shanghai.aliyuncs.com/certificate_01</a></p>
     */
    @NameInMap("CertificateFile")
    public java.io.InputStream certificateFileObject;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a file</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the certificate file. The name must be unique within a project.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ca1.crt</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the project to which the certificate file belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>106560</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ImportCertificateAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ImportCertificateAdvanceRequest self = new ImportCertificateAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public ImportCertificateAdvanceRequest setCertificateFileObject(java.io.InputStream certificateFileObject) {
        this.certificateFileObject = certificateFileObject;
        return this;
    }
    public java.io.InputStream getCertificateFileObject() {
        return this.certificateFileObject;
    }

    public ImportCertificateAdvanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ImportCertificateAdvanceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ImportCertificateAdvanceRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
