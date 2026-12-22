// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexOptionsResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The available options for creating a derived metric under the current atomic metric and statistical period.</p>
     */
    @NameInMap("Data")
    public GetDerivedIndexOptionsResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on the Success field and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, check this message together with Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetDerivedIndexOptionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexOptionsResponseBody self = new GetDerivedIndexOptionsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexOptionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetDerivedIndexOptionsResponseBody setData(GetDerivedIndexOptionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDerivedIndexOptionsResponseBodyData getData() {
        return this.data;
    }

    public GetDerivedIndexOptionsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetDerivedIndexOptionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetDerivedIndexOptionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDerivedIndexOptionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetDerivedIndexOptionsResponseBodyDataParentsBizConditions extends TeaModel {
        /**
         * <p>The ID of the business condition in this group. Specify this value in BizConditionId of the corresponding Parents element.</p>
         * 
         * <strong>example:</strong>
         * <p>223532</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The Chinese name of the business condition.</p>
         * 
         * <strong>example:</strong>
         * <p>Edit c21c3ac0ax</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The English name of the business condition.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ax</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetDerivedIndexOptionsResponseBodyDataParentsBizConditions build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexOptionsResponseBodyDataParentsBizConditions self = new GetDerivedIndexOptionsResponseBodyDataParentsBizConditions();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsBizConditions setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsBizConditions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsBizConditions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths extends TeaModel {
        /**
         * <p>The original value of the statistical path. Pass this value as is to the Path parameter of the corresponding source and dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The English name of the dimension role. If the selected path has a role, pass this value as is to the Role parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>The Chinese name of the dimension role. This value is for display purposes only and cannot be used as the Role parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Associated common dimension</p>
         */
        @NameInMap("RoleDisplayName")
        public String roleDisplayName;

        public static GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths self = new GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths setRoleDisplayName(String roleDisplayName) {
            this.roleDisplayName = roleDisplayName;
            return this;
        }
        public String getRoleDisplayName() {
            return this.roleDisplayName;
        }

    }

    public static class GetDerivedIndexOptionsResponseBodyDataParentsDimensions extends TeaModel {
        /**
         * <p>The Chinese name of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>Joint debugging c21c3ac0an</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The model ID of the candidate dimension. Use this ID together with the selected path and role under this dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The available statistical paths for this dimension. Select one record and use Path and Role as a group. Do not concatenate them manually or mix roles from different paths.</p>
         */
        @NameInMap("Paths")
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths> paths;

        public static GetDerivedIndexOptionsResponseBodyDataParentsDimensions build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexOptionsResponseBodyDataParentsDimensions self = new GetDerivedIndexOptionsResponseBodyDataParentsDimensions();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensions setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexOptionsResponseBodyDataParentsDimensions setPaths(java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensionsPaths> getPaths() {
            return this.paths;
        }

    }

    public static class GetDerivedIndexOptionsResponseBodyDataParents extends TeaModel {
        /**
         * <p>The ID of the source atomic metric in this group. Specify this value in Parents[].AtomicIndexId when creating or updating a derived metric. The source ID of a derived atomic metric may differ from the query input parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The available business conditions for this source. Select at most one condition when filtering is required. If the list is empty, omit BizConditionId for this source.</p>
         */
        @NameInMap("BizConditions")
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsBizConditions> bizConditions;

        /**
         * <p>The available dimensions and statistical paths for this source. You do not need to select a dimension for full-table statistics. The dimensions and roles selected for each source must be consistent.</p>
         */
        @NameInMap("Dimensions")
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensions> dimensions;

        /**
         * <p>The Chinese name of the source atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>Edit c21c3ac0aa</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The English name of the source atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetDerivedIndexOptionsResponseBodyDataParents build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexOptionsResponseBodyDataParents self = new GetDerivedIndexOptionsResponseBodyDataParents();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexOptionsResponseBodyDataParents setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public GetDerivedIndexOptionsResponseBodyDataParents setBizConditions(java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsBizConditions> bizConditions) {
            this.bizConditions = bizConditions;
            return this;
        }
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsBizConditions> getBizConditions() {
            return this.bizConditions;
        }

        public GetDerivedIndexOptionsResponseBodyDataParents setDimensions(java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensions> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParentsDimensions> getDimensions() {
            return this.dimensions;
        }

        public GetDerivedIndexOptionsResponseBodyDataParents setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetDerivedIndexOptionsResponseBodyDataParents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetDerivedIndexOptionsResponseBodyData extends TeaModel {
        /**
         * <p>The candidate items grouped by source atomic metric. A native atomic metric corresponds to itself. A derived atomic metric must be configured separately for each source. Do not reuse candidate items across sources.</p>
         */
        @NameInMap("Parents")
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParents> parents;

        public static GetDerivedIndexOptionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexOptionsResponseBodyData self = new GetDerivedIndexOptionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexOptionsResponseBodyData setParents(java.util.List<GetDerivedIndexOptionsResponseBodyDataParents> parents) {
            this.parents = parents;
            return this;
        }
        public java.util.List<GetDerivedIndexOptionsResponseBodyDataParents> getParents() {
            return this.parents;
        }

    }

}
