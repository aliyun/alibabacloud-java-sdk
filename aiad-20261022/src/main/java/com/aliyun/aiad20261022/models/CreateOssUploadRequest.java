// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class CreateOssUploadRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure idempotence. Keep the same value for retries of the same logical request, and use a new value for a new request. The value can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>559042c9-b928-4aec-ba5f-44bbf6e81ba6</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The file name extension, such as <code>.png</code> or <code>.mp4</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>.png</p>
     */
    @NameInMap("FileExt")
    public String fileExt;

    /**
     * <p>The name of the file to be uploaded. The value can be up to 256 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>travel-cup.png</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The business purpose tag of the file. The value must be 1 to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ImageInput</p>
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
