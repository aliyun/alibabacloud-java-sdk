// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class CreateAttachmentsUploadTaskRequest extends TeaModel {
    /**
     * <p>The lowercase file name extension without a leading dot. Supported image formats include jpg, jpeg, png, bmp, and webp. Supported document and compressed archive formats include md, markdown, pdf, doc, docx, dot, dotx, docm, dotm, rtf, odt, xls, xlsx, xlsm, csv, tsv, ppt, pptx, potx, pptm, potm, ppsm, zip, tar, gz, tgz, bz2, and xz. The actual supported formats are subject to the server-side limits. If the format is not allowed, HTTP 400 (InvalidParameter.FileExtensionNotAllowed) is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>md</p>
     */
    @NameInMap("fileExtension")
    public String fileExtension;

    /**
     * <p>The original file name. We recommend that you include the file extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>report.md</p>
     */
    @NameInMap("sourceName")
    public String sourceName;

    public static CreateAttachmentsUploadTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAttachmentsUploadTaskRequest self = new CreateAttachmentsUploadTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateAttachmentsUploadTaskRequest setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
        return this;
    }
    public String getFileExtension() {
        return this.fileExtension;
    }

    public CreateAttachmentsUploadTaskRequest setSourceName(String sourceName) {
        this.sourceName = sourceName;
        return this;
    }
    public String getSourceName() {
        return this.sourceName;
    }

}
