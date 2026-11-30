// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class CreateOssUploadRequest extends TeaModel {
    /**
     * <p>幂等提交键；同一次逻辑请求重试保持不变，新请求换新值。具体必填性见本行。</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>扩展名，按配置白名单校验，可使用 .png / .mp4 等。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FileExt")
    public String fileExt;

    /**
     * <p>文件名；媒资查询结果中为可下载名称。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>业务用途标记，非空且最长 64 字符；不是 MIME Type 枚举。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FileType")
    public String fileType;

    public static CreateOssUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOssUploadRequest self = new CreateOssUploadRequest();
        return TeaModel.build(map, self);
    }

    public CreateOssUploadRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateOssUploadRequest setFileExt(String fileExt) {
        this.fileExt = fileExt;
        return this;
    }
    public String getFileExt() {
        return this.fileExt;
    }

    public CreateOssUploadRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateOssUploadRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

}
