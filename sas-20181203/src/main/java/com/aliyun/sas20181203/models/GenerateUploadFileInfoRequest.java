// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateUploadFileInfoRequest extends TeaModel {
    /**
     * <p>The upload type. Default value: <strong>Feedback</strong>. Valid values:</p>
     * <ul>
     * <li><strong>Feedback</strong>: Feedback upload.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Feedback</p>
     */
    @NameInMap("Type")
    public String type;

    public static GenerateUploadFileInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateUploadFileInfoRequest self = new GenerateUploadFileInfoRequest();
        return TeaModel.build(map, self);
    }

    public GenerateUploadFileInfoRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
