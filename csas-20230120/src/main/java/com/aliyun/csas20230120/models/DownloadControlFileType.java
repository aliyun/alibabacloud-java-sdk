// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlFileType extends TeaModel {
    @NameInMap("Category")
    public String category;

    @NameInMap("FileId")
    public String fileId;

    @NameInMap("Format")
    public String format;

    public static DownloadControlFileType build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlFileType self = new DownloadControlFileType();
        return TeaModel.build(map, self);
    }

    public DownloadControlFileType setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public DownloadControlFileType setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }
    public String getFileId() {
        return this.fileId;
    }

    public DownloadControlFileType setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

}
