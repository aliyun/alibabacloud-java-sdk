// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SetWorkflowTemplateEffectiveVersionResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The user ID of the creator.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("createdByUserId")
    public Long createdByUserId;

    /**
     * <p>The template description.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard process for handling customer complaints</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The node dependency edges. Each item contains from and to fields that reference stable step IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("edges")
    public java.util.List<java.util.Map<String, ?>> edges;

    /**
     * <p>The current effective version number of the template. An empty value indicates that only a draft exists and the template cannot be used for work items.</p>
     * 
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("effectiveVersion")
    public String effectiveVersion;

    /**
     * <p>The creation time in ISO 8601 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-05T08:00:00Z</p>
     */
    @NameInMap("gmtCreate")
    public String gmtCreate;

    /**
     * <p>The modification time in ISO 8601 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-05T08:00:00Z</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>The optional canvas layout, indexed by step ID. This field only affects the display and does not determine dependencies.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;collect&quot;:{&quot;x&quot;:0,&quot;y&quot;:0},&quot;review&quot;:{&quot;x&quot;:240,&quot;y&quot;:0}}</p>
     */
    @NameInMap("layout")
    public java.util.Map<String, ?> layout;

    /**
     * <p>The error description.</p>
     * 
     * <strong>example:</strong>
     * <p>The requested resource does not exist</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The step name. This field can be empty for drafts but is required upon submission.</p>
     * 
     * <strong>example:</strong>
     * <p>Customer complaint handling process</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The template structure version. The current value is 2, which is independent of the business version vN.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("schemaVersion")
    public Long schemaVersion;

    /**
     * <p>The ordered steps.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;stepId&quot;:&quot;collect&quot;,&quot;sortOrder&quot;:1,&quot;name&quot;:&quot;Collect customer information&quot;}]</p>
     */
    @NameInMap("steps")
    public java.util.List<SetWorkflowTemplateEffectiveVersionResponseBodySteps> steps;

    /**
     * <p>The template ID.</p>
     * 
     * <strong>example:</strong>
     * <p>tpl_9401</p>
     */
    @NameInMap("templateId")
    public String templateId;

    /**
     * <p>The version number to which the returned content belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("version")
    public String version;

    /**
     * <p>The change description for this version. An empty value indicates that no description is provided.</p>
     * 
     * <strong>example:</strong>
     * <p>Added a review step</p>
     */
    @NameInMap("versionDescription")
    public String versionDescription;

    /**
     * <p>The version status. Valid values: DRAFT (draft) and SUBMITTED (submitted).</p>
     * 
     * <strong>example:</strong>
     * <p>SUBMITTED</p>
     */
    @NameInMap("versionStatus")
    public String versionStatus;

    public static SetWorkflowTemplateEffectiveVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetWorkflowTemplateEffectiveVersionResponseBody self = new SetWorkflowTemplateEffectiveVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setCreatedByUserId(Long createdByUserId) {
        this.createdByUserId = createdByUserId;
        return this;
    }
    public Long getCreatedByUserId() {
        return this.createdByUserId;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setEdges(java.util.List<java.util.Map<String, ?>> edges) {
        this.edges = edges;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getEdges() {
        return this.edges;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setEffectiveVersion(String effectiveVersion) {
        this.effectiveVersion = effectiveVersion;
        return this;
    }
    public String getEffectiveVersion() {
        return this.effectiveVersion;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setGmtCreate(String gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setLayout(java.util.Map<String, ?> layout) {
        this.layout = layout;
        return this;
    }
    public java.util.Map<String, ?> getLayout() {
        return this.layout;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setSchemaVersion(Long schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public Long getSchemaVersion() {
        return this.schemaVersion;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setSteps(java.util.List<SetWorkflowTemplateEffectiveVersionResponseBodySteps> steps) {
        this.steps = steps;
        return this;
    }
    public java.util.List<SetWorkflowTemplateEffectiveVersionResponseBodySteps> getSteps() {
        return this.steps;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setVersionDescription(String versionDescription) {
        this.versionDescription = versionDescription;
        return this;
    }
    public String getVersionDescription() {
        return this.versionDescription;
    }

    public SetWorkflowTemplateEffectiveVersionResponseBody setVersionStatus(String versionStatus) {
        this.versionStatus = versionStatus;
        return this;
    }
    public String getVersionStatus() {
        return this.versionStatus;
    }

    public static class SetWorkflowTemplateEffectiveVersionResponseBodySteps extends TeaModel {
        /**
         * <p>The model tier.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("modelMode")
        public String modelMode;

        /**
         * <p>The step name. This field can be empty for drafts but is required upon submission.</p>
         * 
         * <strong>example:</strong>
         * <p>Collect customer information</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The name of the agent owner.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ownerAgentName")
        public String ownerAgentName;

        /**
         * <p>The owner type. Valid values: MEMBER (human) and AGENT (agent).</p>
         * 
         * <strong>example:</strong>
         * <p>MEMBER</p>
         */
        @NameInMap("ownerType")
        public String ownerType;

        /**
         * <p>The user ID of the human owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ownerUserId")
        public Long ownerUserId;

        /**
         * <p>Specifies whether to manually review the output. Default value: false. This feature can be enabled only for digital employees, and review tasks are automatically sent to the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("reviewOutput")
        public Boolean reviewOutput;

        /**
         * <p>The list of reviewer user IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("reviewerUserIds")
        public java.util.List<Long> reviewerUserIds;

        /**
         * <p>The step order.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("sortOrder")
        public Long sortOrder;

        /**
         * <p>The display text derived from ordered segments. Fixed titles are not added, and the text is not stored independently.</p>
         * 
         * <strong>example:</strong>
         * <p>Collect customer information and submit it to the owner for review</p>
         */
        @NameInMap("specification")
        public String specification;

        /**
         * <p>The array of ordered segments. Supported types include text, mention, skill, app, files, and web_search. The referenced identities and order are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;text&quot;:&quot;Collect customer information&quot;}]</p>
         */
        @NameInMap("specificationJson")
        public java.util.List<java.util.Map<String, ?>> specificationJson;

        /**
         * <p>The step ID.</p>
         * 
         * <strong>example:</strong>
         * <p>collect</p>
         */
        @NameInMap("stepId")
        public String stepId;

        public static SetWorkflowTemplateEffectiveVersionResponseBodySteps build(java.util.Map<String, ?> map) throws Exception {
            SetWorkflowTemplateEffectiveVersionResponseBodySteps self = new SetWorkflowTemplateEffectiveVersionResponseBodySteps();
            return TeaModel.build(map, self);
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setModelMode(String modelMode) {
            this.modelMode = modelMode;
            return this;
        }
        public String getModelMode() {
            return this.modelMode;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setOwnerAgentName(String ownerAgentName) {
            this.ownerAgentName = ownerAgentName;
            return this;
        }
        public String getOwnerAgentName() {
            return this.ownerAgentName;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setOwnerType(String ownerType) {
            this.ownerType = ownerType;
            return this;
        }
        public String getOwnerType() {
            return this.ownerType;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setOwnerUserId(Long ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }
        public Long getOwnerUserId() {
            return this.ownerUserId;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setReviewOutput(Boolean reviewOutput) {
            this.reviewOutput = reviewOutput;
            return this;
        }
        public Boolean getReviewOutput() {
            return this.reviewOutput;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setReviewerUserIds(java.util.List<Long> reviewerUserIds) {
            this.reviewerUserIds = reviewerUserIds;
            return this;
        }
        public java.util.List<Long> getReviewerUserIds() {
            return this.reviewerUserIds;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setSortOrder(Long sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }
        public Long getSortOrder() {
            return this.sortOrder;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setSpecification(String specification) {
            this.specification = specification;
            return this;
        }
        public String getSpecification() {
            return this.specification;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setSpecificationJson(java.util.List<java.util.Map<String, ?>> specificationJson) {
            this.specificationJson = specificationJson;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getSpecificationJson() {
            return this.specificationJson;
        }

        public SetWorkflowTemplateEffectiveVersionResponseBodySteps setStepId(String stepId) {
            this.stepId = stepId;
            return this;
        }
        public String getStepId() {
            return this.stepId;
        }

    }

}
