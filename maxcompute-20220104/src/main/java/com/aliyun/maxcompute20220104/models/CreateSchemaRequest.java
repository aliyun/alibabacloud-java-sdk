// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateSchemaRequest extends TeaModel {
    /**
     * <p>The comment for the schema.</p>
     * 
     * <strong>example:</strong>
     * <p>Used to organize sample data</p>
     */
    @NameInMap("comment")
    public String comment;

    public static CreateSchemaRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSchemaRequest self = new CreateSchemaRequest();
        return TeaModel.build(map, self);
    }

    public CreateSchemaRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

}
