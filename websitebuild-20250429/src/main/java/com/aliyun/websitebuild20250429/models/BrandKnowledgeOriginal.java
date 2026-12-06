// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeOriginal extends TeaModel {
    /**
     * <p>The temporary download URL used to access the original document.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/download/example.pdf">https://example.com/download/example.pdf</a></p>
     */
    @NameInMap("DownloadUrl")
    public String downloadUrl;

    /**
     * <p>The expiration time of the temporary link, represented as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795659000000</p>
     */
    @NameInMap("ExpiresAt")
    public Long expiresAt;

    public static BrandKnowledgeOriginal build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeOriginal self = new BrandKnowledgeOriginal();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeOriginal setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public BrandKnowledgeOriginal setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public Long getExpiresAt() {
        return this.expiresAt;
    }

}
