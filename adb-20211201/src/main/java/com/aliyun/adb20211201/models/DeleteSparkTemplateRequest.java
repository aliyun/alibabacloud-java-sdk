// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class DeleteSparkTemplateRequest extends TeaModel {
    /**
     * <p>&lt;props=&quot;china&quot;&gt;The ID of the Enterprise Edition, Basic Edition, or Data Lakehouse Edition cluster.
     * &lt;props=&quot;intl&quot;&gt;The ID of the Data Lakehouse Edition cluster.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-bp11q28kvl688****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The directory ID or application ID of the template file to delete.</p>
     * <blockquote>
     * <ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/612467.html">GetSparkTemplateFullTree</a> operation to query the directory ID or application ID.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>If you specify a directory ID, the directory and all application template files in the directory are deleted.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>725204</p>
     */
    @NameInMap("Id")
    public Long id;

    public static DeleteSparkTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSparkTemplateRequest self = new DeleteSparkTemplateRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSparkTemplateRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DeleteSparkTemplateRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
