// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlFileTypeGroup extends TeaModel {
    @NameInMap("Category")
    public String category;

    @NameInMap("Count")
    public Integer count;

    @NameInMap("Model")
    public java.util.List<DownloadControlFileType> model;

    public static DownloadControlFileTypeGroup build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlFileTypeGroup self = new DownloadControlFileTypeGroup();
        return TeaModel.build(map, self);
    }

    public DownloadControlFileTypeGroup setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public DownloadControlFileTypeGroup setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public DownloadControlFileTypeGroup setModel(java.util.List<DownloadControlFileType> model) {
        this.model = model;
        return this;
    }
    public java.util.List<DownloadControlFileType> getModel() {
        return this.model;
    }

}
