// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateDataQualityTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the owner.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000001</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The ID of the DataWorks workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The detailed configuration spec code of the rule template. For more information, see <a href="https://help.aliyun.com/document_detail/2963394.html">Data quality spec configuration guide</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>name: Order table row count check
     * catalog: Data quality/Completeness
     * assertion: &quot;row_count &gt; 0&quot;</p>
     */
    @NameInMap("Spec")
    public String spec;

    public static CreateDataQualityTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataQualityTemplateRequest self = new CreateDataQualityTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataQualityTemplateRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public CreateDataQualityTemplateRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public CreateDataQualityTemplateRequest setSpec(String spec) {
        this.spec = spec;
        return this;
    }
    public String getSpec() {
        return this.spec;
    }

}
