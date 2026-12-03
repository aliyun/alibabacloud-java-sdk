// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UploadFileAdvanceRequest extends TeaModel {
    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The type of the refresh or prefetch task. Valid values:</p>
     * <ul>
     * <li><strong>file</strong>: file refresh. This is the default value.</li>
     * <li><strong>preload</strong>: file prefetch.</li>
     * <li><strong>directory</strong>: directory refresh.</li>
     * <li><strong>ignoreParams</strong>: parameter-ignored refresh.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>file</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The name of the upload task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>purge_task_2024_11_11</p>
     */
    @NameInMap("UploadTaskName")
    public String uploadTaskName;

    /**
     * <p>The URL of the file stored in OSS for refresh or prefetch. The Url parameter accepts URLs in the following formats:</p>
     * <ul>
     * <li><p>Transit URL (recommended): automatically generated through the file transfer feature in the ESA console or SDK.</p>
     * </li>
     * <li><p>OSS pre-signed HTTPS URL: generated after you upload the file to an authorized OSS bucket. The isFileTransferUrl field indicates whether the transit URL mode is used.</p>
     * </li>
     * <li><p>Any publicly accessible HTTP(S) URL: in non-SDK scenarios, you can upload the file to any publicly accessible HTTP service and enter the URL. The URL is not limited to an OSS address.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://XXXXXX.oss-cn-hangzhou.aliyuncs.com/%7Bprefix%7D_%7Baccount_uid%7D_%7Bhash%7D">https://XXXXXX.oss-cn-hangzhou.aliyuncs.com/{prefix}_{account_uid}_{hash}</a></p>
     */
    @NameInMap("Url")
    public java.io.InputStream urlObject;

    public static UploadFileAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadFileAdvanceRequest self = new UploadFileAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public UploadFileAdvanceRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public UploadFileAdvanceRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public UploadFileAdvanceRequest setUploadTaskName(String uploadTaskName) {
        this.uploadTaskName = uploadTaskName;
        return this;
    }
    public String getUploadTaskName() {
        return this.uploadTaskName;
    }

    public UploadFileAdvanceRequest setUrlObject(java.io.InputStream urlObject) {
        this.urlObject = urlObject;
        return this;
    }
    public java.io.InputStream getUrlObject() {
        return this.urlObject;
    }

}
