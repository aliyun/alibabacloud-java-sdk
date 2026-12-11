// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetCollaborationGroupBusinessScopeOptionsResponseBody extends TeaModel {
    /**
     * <p>The attribute candidates for the core object, selected direct relations, two-hop relations, and analysis views.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;attributes&quot;:[{&quot;disabledReason&quot;:null,&quot;displayName&quot;:&quot;Name&quot;,&quot;name&quot;:&quot;name&quot;,&quot;readable&quot;:true}],&quot;forbiddenCount&quot;:0,&quot;selectedAttributeNames&quot;:[&quot;name&quot;],&quot;selectedCount&quot;:1,&quot;targetDisplayName&quot;:&quot;Opportunity&quot;,&quot;targetKind&quot;:&quot;object_type&quot;,&quot;targetName&quot;:&quot;opportunity&quot;,&quot;totalCount&quot;:10}]</p>
     */
    @NameInMap("attributeOptions")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions> attributeOptions;

    /**
     * <p>The business execution status code. The value is 200 if the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The analysis view candidates directly related to the core object.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;displayName&quot;:&quot;Opportunity Summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;]}]</p>
     */
    @NameInMap("directAnalysisViews")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews> directAnalysisViews;

    /**
     * <p>The one-level direct relation candidates of the core object.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;displayName&quot;:&quot;Associated Customer&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;targetObjectType&quot;:&quot;account&quot;}]</p>
     */
    @NameInMap("directRelations")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations> directRelations;

    /**
     * <p>The graphs that can be configured by the current administrator.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;displayName&quot;:&quot;Sales Graph&quot;,&quot;graphName&quot;:&quot;sales_graph&quot;}]</p>
     */
    @NameInMap("graphs")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs> graphs;

    /**
     * <p>The two-hop candidates of the selected direct relations that can be further expanded.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;displayName&quot;:&quot;Customer Manager&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;}]</p>
     */
    @NameInMap("indirectRelations")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations> indirectRelations;

    /**
     * <p>The business result description. It contains the error message if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The candidates that can be used as core object types.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;allDisabledReason&quot;:null,&quot;canSelectAll&quot;:true,&quot;displayName&quot;:&quot;Opportunity&quot;,&quot;name&quot;:&quot;opportunity&quot;}]</p>
     */
    @NameInMap("objectTypes")
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes> objectTypes;

    /**
     * <p>The tracking ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetCollaborationGroupBusinessScopeOptionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCollaborationGroupBusinessScopeOptionsResponseBody self = new GetCollaborationGroupBusinessScopeOptionsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setAttributeOptions(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions> attributeOptions) {
        this.attributeOptions = attributeOptions;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions> getAttributeOptions() {
        return this.attributeOptions;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setDirectAnalysisViews(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews> directAnalysisViews) {
        this.directAnalysisViews = directAnalysisViews;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews> getDirectAnalysisViews() {
        return this.directAnalysisViews;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setDirectRelations(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations> directRelations) {
        this.directRelations = directRelations;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations> getDirectRelations() {
        return this.directRelations;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setGraphs(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs> graphs) {
        this.graphs = graphs;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs> getGraphs() {
        return this.graphs;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setIndirectRelations(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations> indirectRelations) {
        this.indirectRelations = indirectRelations;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations> getIndirectRelations() {
        return this.indirectRelations;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setObjectTypes(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes> objectTypes) {
        this.objectTypes = objectTypes;
        return this;
    }
    public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes> getObjectTypes() {
        return this.objectTypes;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes extends TeaModel {
        /**
         * <p>The reason why the attribute cannot be selected. The value is null if the attribute is readable.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_READ_PERMISSION</p>
         */
        @NameInMap("disabledReason")
        public String disabledReason;

        /**
         * <p>The display name of the attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>Name</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name of the attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Specifies whether the current administrator has read permissions on the attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("readable")
        public Boolean readable;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes setDisabledReason(String disabledReason) {
            this.disabledReason = disabledReason;
            return this;
        }
        public String getDisabledReason() {
            return this.disabledReason;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes setReadable(Boolean readable) {
            this.readable = readable;
            return this;
        }
        public Boolean getReadable() {
            return this.readable;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions extends TeaModel {
        /**
         * <p>The attribute candidates for the target.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;disabledReason&quot;:null,&quot;displayName&quot;:&quot;Name&quot;,&quot;name&quot;:&quot;name&quot;,&quot;readable&quot;:true}]</p>
         */
        @NameInMap("attributes")
        public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes> attributes;

        /**
         * <p>The number of attributes for which you do not have read permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("forbiddenCount")
        public Integer forbiddenCount;

        /**
         * <p>The default selected attributes. If a configuration is saved, this is the whitelist. If no configuration is saved, this includes all readable attributes.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
         */
        @NameInMap("selectedAttributeNames")
        public java.util.List<String> selectedAttributeNames;

        /**
         * <p>The number of selected attributes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("selectedCount")
        public Integer selectedCount;

        /**
         * <p>The display name of the target.</p>
         * 
         * <strong>example:</strong>
         * <p>Opportunity</p>
         */
        @NameInMap("targetDisplayName")
        public String targetDisplayName;

        /**
         * <p>The target type. Valid values: object_type and analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>object_type</p>
         */
        @NameInMap("targetKind")
        public String targetKind;

        /**
         * <p>The technical name of the target.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity</p>
         */
        @NameInMap("targetName")
        public String targetName;

        /**
         * <p>The total number of attributes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("totalCount")
        public Integer totalCount;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setAttributes(java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.List<GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptionsAttributes> getAttributes() {
            return this.attributes;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setForbiddenCount(Integer forbiddenCount) {
            this.forbiddenCount = forbiddenCount;
            return this;
        }
        public Integer getForbiddenCount() {
            return this.forbiddenCount;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setSelectedAttributeNames(java.util.List<String> selectedAttributeNames) {
            this.selectedAttributeNames = selectedAttributeNames;
            return this;
        }
        public java.util.List<String> getSelectedAttributeNames() {
            return this.selectedAttributeNames;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setSelectedCount(Integer selectedCount) {
            this.selectedCount = selectedCount;
            return this;
        }
        public Integer getSelectedCount() {
            return this.selectedCount;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setTargetDisplayName(String targetDisplayName) {
            this.targetDisplayName = targetDisplayName;
            return this;
        }
        public String getTargetDisplayName() {
            return this.targetDisplayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setTargetKind(String targetKind) {
            this.targetKind = targetKind;
            return this;
        }
        public String getTargetKind() {
            return this.targetKind;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setTargetName(String targetName) {
            this.targetName = targetName;
            return this;
        }
        public String getTargetName() {
            return this.targetName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyAttributeOptions setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews extends TeaModel {
        /**
         * <p>The technical name of the analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity_summary</p>
         */
        @NameInMap("analysisName")
        public String analysisName;

        /**
         * <p>The display name of the analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>Opportunity Summary</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name path of the relation from the core object to the analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;summarized_by&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews setAnalysisName(String analysisName) {
            this.analysisName = analysisName;
            return this;
        }
        public String getAnalysisName() {
            return this.analysisName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectAnalysisViews setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations extends TeaModel {
        /**
         * <p>The display name of the relation.</p>
         * 
         * <strong>example:</strong>
         * <p>Associated Customer</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name path of the one-hop relation starting from the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;belongs_to&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        /**
         * <p>The technical name of the related object type.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("targetObjectType")
        public String targetObjectType;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyDirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs extends TeaModel {
        /**
         * <p>The display name of the graph.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Graph</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name of the graph.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        @NameInMap("graphName")
        public String graphName;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyGraphs setGraphName(String graphName) {
            this.graphName = graphName;
            return this;
        }
        public String getGraphName() {
            return this.graphName;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations extends TeaModel {
        /**
         * <p>The display name of the relation.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer Manager</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name path of the two-hop relation starting from the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;belongs_to&quot;,&quot;managed_by&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        /**
         * <p>The technical name of the related object type.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("targetObjectType")
        public String targetObjectType;

        /**
         * <p>The selected direct relation object type that the two-hop path passes through.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("viaObjectType")
        public String viaObjectType;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyIndirectRelations setViaObjectType(String viaObjectType) {
            this.viaObjectType = viaObjectType;
            return this;
        }
        public String getViaObjectType() {
            return this.viaObjectType;
        }

    }

    public static class GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes extends TeaModel {
        /**
         * <p>The prompt when all data cannot be selected. The value is null if all data can be selected.</p>
         * 
         * <strong>example:</strong>
         * <p>You do not have permissions on all data of this object type</p>
         */
        @NameInMap("allDisabledReason")
        public String allDisabledReason;

        /**
         * <p>Specifies whether you have permissions on all data of the object type.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("canSelectAll")
        public Boolean canSelectAll;

        /**
         * <p>The display name of the object type.</p>
         * 
         * <strong>example:</strong>
         * <p>Opportunity</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The technical name of the object type.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity</p>
         */
        @NameInMap("name")
        public String name;

        public static GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes self = new GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes setAllDisabledReason(String allDisabledReason) {
            this.allDisabledReason = allDisabledReason;
            return this;
        }
        public String getAllDisabledReason() {
            return this.allDisabledReason;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes setCanSelectAll(Boolean canSelectAll) {
            this.canSelectAll = canSelectAll;
            return this;
        }
        public Boolean getCanSelectAll() {
            return this.canSelectAll;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBodyObjectTypes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
