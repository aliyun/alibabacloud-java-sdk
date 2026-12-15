// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ResolveIncidentRequest extends TeaModel {
    /**
     * <p>The contact ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>user-contact-001</p>
     */
    @NameInMap("operatorContactId")
    public String operatorContactId;

    /**
     * <p>The name of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhang San</p>
     */
    @NameInMap("operatorName")
    public String operatorName;

    /**
     * <p>The root cause category.</p>
     * 
     * <strong>example:</strong>
     * <p>CONFIGURATION_ERROR</p>
     */
    @NameInMap("rootCauseCategory")
    public String rootCauseCategory;

    /**
     * <p>The description of the Solutions.</p>
     * 
     * <strong>example:</strong>
     * <p>Normal operation restored after restarting the service</p>
     */
    @NameInMap("solution")
    public String solution;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ResolveIncidentRequest build(java.util.Map<String, ?> map) throws Exception {
        ResolveIncidentRequest self = new ResolveIncidentRequest();
        return TeaModel.build(map, self);
    }

    public ResolveIncidentRequest setOperatorContactId(String operatorContactId) {
        this.operatorContactId = operatorContactId;
        return this;
    }
    public String getOperatorContactId() {
        return this.operatorContactId;
    }

    public ResolveIncidentRequest setOperatorName(String operatorName) {
        this.operatorName = operatorName;
        return this;
    }
    public String getOperatorName() {
        return this.operatorName;
    }

    public ResolveIncidentRequest setRootCauseCategory(String rootCauseCategory) {
        this.rootCauseCategory = rootCauseCategory;
        return this;
    }
    public String getRootCauseCategory() {
        return this.rootCauseCategory;
    }

    public ResolveIncidentRequest setSolution(String solution) {
        this.solution = solution;
        return this;
    }
    public String getSolution() {
        return this.solution;
    }

    public ResolveIncidentRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
