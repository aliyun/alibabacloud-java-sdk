// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetFailFileRequest extends TeaModel {
    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="~~ListSites~~">ListSites</a> operation.</p>
     * <blockquote>
     * <p>Notice: This parameter is required when you query failed files.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456789****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The file upload task ID. You can obtain the task ID by calling the <a href="https://help.aliyun.com/document_detail/2850466.html">UploadFile</a> operation to create an upload task, or by calling the <a href="https://help.aliyun.com/document_detail/2851127.html">ListUploadTasks</a> operation to query existing tasks.</p>
     * <blockquote>
     * <p>Notice: This parameter is required. If it is not provided, the operation returns InvalidParameters(400). If a non-existent task ID is specified, the operation returns InvalidTaskId.Malformed(400).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1593805857882113</p>
     */
    @NameInMap("UploadId")
    public Long uploadId;

    public static GetFailFileRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFailFileRequest self = new GetFailFileRequest();
        return TeaModel.build(map, self);
    }

    public GetFailFileRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public GetFailFileRequest setUploadId(Long uploadId) {
        this.uploadId = uploadId;
        return this;
    }
    public Long getUploadId() {
        return this.uploadId;
    }

}
