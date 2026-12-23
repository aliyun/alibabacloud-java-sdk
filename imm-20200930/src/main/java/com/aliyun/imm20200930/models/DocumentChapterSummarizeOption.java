// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class DocumentChapterSummarizeOption extends TeaModel {
    @NameInMap("Limit")
    public Integer limit;

    @NameInMap("Marker")
    public Integer marker;

    @NameInMap("Version")
    public String version;

    public static DocumentChapterSummarizeOption build(java.util.Map<String, ?> map) throws Exception {
        DocumentChapterSummarizeOption self = new DocumentChapterSummarizeOption();
        return TeaModel.build(map, self);
    }

    public DocumentChapterSummarizeOption setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public DocumentChapterSummarizeOption setMarker(Integer marker) {
        this.marker = marker;
        return this;
    }
    public Integer getMarker() {
        return this.marker;
    }

    public DocumentChapterSummarizeOption setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
