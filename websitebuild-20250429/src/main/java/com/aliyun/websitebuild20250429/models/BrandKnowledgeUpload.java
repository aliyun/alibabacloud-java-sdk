// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeUpload extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("DocumentId")
    public String documentId;

    /**
     * <strong>example:</strong>
     * <p>1795659000000</p>
     */
    @NameInMap("ExpiresAt")
    public Long expiresAt;

    /**
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;example/document.pdf&quot;}</p>
     */
    @NameInMap("FormFields")
    public java.util.Map<String, String> formFields;

    /**
     * <strong>example:</strong>
     * <p>{&quot;Content-Type&quot;:&quot;application/pdf&quot;}</p>
     */
    @NameInMap("Headers")
    public java.util.Map<String, String> headers;

    /**
     * <strong>example:</strong>
     * <p>POST</p>
     */
    @NameInMap("Method")
    public String method;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/upload">https://example.com/upload</a></p>
     */
    @NameInMap("UploadUrl")
    public String uploadUrl;

    public static BrandKnowledgeUpload build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeUpload self = new BrandKnowledgeUpload();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeUpload setDocumentId(String documentId) {
        this.documentId = documentId;
        return this;
    }
    public String getDocumentId() {
        return this.documentId;
    }

    public BrandKnowledgeUpload setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public Long getExpiresAt() {
        return this.expiresAt;
    }

    public BrandKnowledgeUpload setFormFields(java.util.Map<String, String> formFields) {
        this.formFields = formFields;
        return this;
    }
    public java.util.Map<String, String> getFormFields() {
        return this.formFields;
    }

    public BrandKnowledgeUpload setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BrandKnowledgeUpload setMethod(String method) {
        this.method = method;
        return this;
    }
    public String getMethod() {
        return this.method;
    }

    public BrandKnowledgeUpload setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    public String getUploadUrl() {
        return this.uploadUrl;
    }

}
