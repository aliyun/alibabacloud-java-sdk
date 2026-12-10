// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectCaseResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetTestObjectCaseResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetTestObjectCaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectCaseResponseBody self = new GetTestObjectCaseResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTestObjectCaseResponseBody setData(GetTestObjectCaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTestObjectCaseResponseBodyData getData() {
        return this.data;
    }

    public GetTestObjectCaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetTestObjectCaseResponseBodyDataCaseRef extends TeaModel {
        /**
         * <p>对象管理用例的数值 ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseId")
        public Long caseId;

        /**
         * <p>不可变用例版本号。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseVersion")
        public Long caseVersion;

        /**
         * <p>该用例版本的 SHA-256 内容摘要。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ContentDigest")
        public String contentDigest;

        /**
         * <p>保存用例正文的固定 Git 提交。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("GitCommit")
        public String gitCommit;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("GitPath")
        public String gitPath;

        /**
         * <p>已授权工作空间 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static GetTestObjectCaseResponseBodyDataCaseRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectCaseResponseBodyDataCaseRef self = new GetTestObjectCaseResponseBodyDataCaseRef();
            return TeaModel.build(map, self);
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setCaseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }
        public Long getCaseId() {
            return this.caseId;
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setCaseVersion(Long caseVersion) {
            this.caseVersion = caseVersion;
            return this;
        }
        public Long getCaseVersion() {
            return this.caseVersion;
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setContentDigest(String contentDigest) {
            this.contentDigest = contentDigest;
            return this;
        }
        public String getContentDigest() {
            return this.contentDigest;
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setGitCommit(String gitCommit) {
            this.gitCommit = gitCommit;
            return this;
        }
        public String getGitCommit() {
            return this.gitCommit;
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setGitPath(String gitPath) {
            this.gitPath = gitPath;
            return this;
        }
        public String getGitPath() {
            return this.gitPath;
        }

        public GetTestObjectCaseResponseBodyDataCaseRef setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class GetTestObjectCaseResponseBodyDataContent extends TeaModel {
        @NameInMap("Expect")
        public Object expect;

        @NameInMap("Input")
        public Object input;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Parameters")
        public java.util.Map<String, ?> parameters;

        /**
         * <p>用例正文内的相对脚本引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ScriptRefs")
        public java.util.List<String> scriptRefs;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Steps")
        public java.util.List<java.util.Map<String, ?>> steps;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("UnitTests")
        public java.util.List<java.util.Map<String, ?>> unitTests;

        public static GetTestObjectCaseResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectCaseResponseBodyDataContent self = new GetTestObjectCaseResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public GetTestObjectCaseResponseBodyDataContent setExpect(Object expect) {
            this.expect = expect;
            return this;
        }
        public Object getExpect() {
            return this.expect;
        }

        public GetTestObjectCaseResponseBodyDataContent setInput(Object input) {
            this.input = input;
            return this;
        }
        public Object getInput() {
            return this.input;
        }

        public GetTestObjectCaseResponseBodyDataContent setParameters(java.util.Map<String, ?> parameters) {
            this.parameters = parameters;
            return this;
        }
        public java.util.Map<String, ?> getParameters() {
            return this.parameters;
        }

        public GetTestObjectCaseResponseBodyDataContent setScriptRefs(java.util.List<String> scriptRefs) {
            this.scriptRefs = scriptRefs;
            return this;
        }
        public java.util.List<String> getScriptRefs() {
            return this.scriptRefs;
        }

        public GetTestObjectCaseResponseBodyDataContent setSteps(java.util.List<java.util.Map<String, ?>> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getSteps() {
            return this.steps;
        }

        public GetTestObjectCaseResponseBodyDataContent setUnitTests(java.util.List<java.util.Map<String, ?>> unitTests) {
            this.unitTests = unitTests;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getUnitTests() {
            return this.unitTests;
        }

    }

    public static class GetTestObjectCaseResponseBodyDataDesignFeatures extends TeaModel {
        /**
         * <p>功能目前所在的模块，归档时省略。</p>
         */
        @NameInMap("CurrentModuleId")
        public String currentModuleId;

        /**
         * <p>功能目录中的真实功能 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("FeatureId")
        public String featureId;

        /**
         * <p>用例版本与功能的显式关联来源。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("RelationSource")
        public String relationSource;

        public static GetTestObjectCaseResponseBodyDataDesignFeatures build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectCaseResponseBodyDataDesignFeatures self = new GetTestObjectCaseResponseBodyDataDesignFeatures();
            return TeaModel.build(map, self);
        }

        public GetTestObjectCaseResponseBodyDataDesignFeatures setCurrentModuleId(String currentModuleId) {
            this.currentModuleId = currentModuleId;
            return this;
        }
        public String getCurrentModuleId() {
            return this.currentModuleId;
        }

        public GetTestObjectCaseResponseBodyDataDesignFeatures setFeatureId(String featureId) {
            this.featureId = featureId;
            return this;
        }
        public String getFeatureId() {
            return this.featureId;
        }

        public GetTestObjectCaseResponseBodyDataDesignFeatures setRelationSource(String relationSource) {
            this.relationSource = relationSource;
            return this;
        }
        public String getRelationSource() {
            return this.relationSource;
        }

    }

    public static class GetTestObjectCaseResponseBodyData extends TeaModel {
        /**
         * <p>该固定用例版本的已验证引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseRef")
        public GetTestObjectCaseResponseBodyDataCaseRef caseRef;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Content")
        public GetTestObjectCaseResponseBodyDataContent content;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>该固定版本已记录的功能设计关联，空数组表示无可见关联。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("DesignFeatures")
        public java.util.List<GetTestObjectCaseResponseBodyDataDesignFeatures> designFeatures;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Priority")
        public String priority;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetTestObjectCaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectCaseResponseBodyData self = new GetTestObjectCaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTestObjectCaseResponseBodyData setCaseRef(GetTestObjectCaseResponseBodyDataCaseRef caseRef) {
            this.caseRef = caseRef;
            return this;
        }
        public GetTestObjectCaseResponseBodyDataCaseRef getCaseRef() {
            return this.caseRef;
        }

        public GetTestObjectCaseResponseBodyData setContent(GetTestObjectCaseResponseBodyDataContent content) {
            this.content = content;
            return this;
        }
        public GetTestObjectCaseResponseBodyDataContent getContent() {
            return this.content;
        }

        public GetTestObjectCaseResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetTestObjectCaseResponseBodyData setDesignFeatures(java.util.List<GetTestObjectCaseResponseBodyDataDesignFeatures> designFeatures) {
            this.designFeatures = designFeatures;
            return this;
        }
        public java.util.List<GetTestObjectCaseResponseBodyDataDesignFeatures> getDesignFeatures() {
            return this.designFeatures;
        }

        public GetTestObjectCaseResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetTestObjectCaseResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetTestObjectCaseResponseBodyData setPriority(String priority) {
            this.priority = priority;
            return this;
        }
        public String getPriority() {
            return this.priority;
        }

        public GetTestObjectCaseResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
