// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateDataQualityTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the custom rule template. You can obtain the ID from the <code>PageInfo.DataQualityTemplates[].Id</code> parameter in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityTemplates">ListDataQualityTemplates</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>USER_DEFINED:2001</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The account ID of the owner.</p>
     * 
     * <strong>example:</strong>
     * <p>95279527****</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The project ID.</p>
     * 
     * <strong>example:</strong>
     * <p>100001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The rule template configuration, passed as a string in YAML format. For more information about the configuration items, see <a href="https://help.aliyun.com/document_detail/2963394.html">Data quality spec configuration</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>name: Order table row count check
     * catalog: Data quality/Completeness
     * assertion: &quot;row_count &gt; 0&quot;</p>
     */
    @NameInMap("Spec")
    public String spec;

    public static UpdateDataQualityTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataQualityTemplateRequest self = new UpdateDataQualityTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataQualityTemplateRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public UpdateDataQualityTemplateRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateDataQualityTemplateRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public UpdateDataQualityTemplateRequest setSpec(String spec) {
        this.spec = spec;
        return this;
    }
    public String getSpec() {
        return this.spec;
    }

}
