// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListInstancesResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP status code returned by the backend.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The pagination result.</p>
     */
    @NameInMap("PageResult")
    public ListInstancesResponseBodyPageResult pageResult;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesResponseBody self = new ListInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListInstancesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListInstancesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListInstancesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListInstancesResponseBody setPageResult(ListInstancesResponseBodyPageResult pageResult) {
        this.pageResult = pageResult;
        return this;
    }
    public ListInstancesResponseBodyPageResult getPageResult() {
        return this.pageResult;
    }

    public ListInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListInstancesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto extends TeaModel {
        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-123456</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The resource group name.</p>
         * 
         * <strong>example:</strong>
         * <p>Default resource group</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The resource group status.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto self = new ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto extends TeaModel {
        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-123456</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The resource group name.</p>
         * 
         * <strong>example:</strong>
         * <p>Default resource group</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The resource group status.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto self = new ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoCreator extends TeaModel {
        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>21313112</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListInstancesResponseBodyPageResultDataNodeInfoCreator build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoCreator self = new ListInstancesResponseBodyPageResultDataNodeInfoCreator();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoCreator setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoCreator setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig extends TeaModel {
        /**
         * <p>The directory path.</p>
         * 
         * <strong>example:</strong>
         * <p>/Default directory</p>
         */
        @NameInMap("Directory")
        public String directory;

        /**
         * <p>The menu tree type, which is consistent with the enumeration defined in the resource subdomain.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TreeNodeCategory")
        public Integer treeNodeCategory;

        public static ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig self = new ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig setDirectory(String directory) {
            this.directory = directory;
            return this;
        }
        public String getDirectory() {
            return this.directory;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig setTreeNodeCategory(Integer treeNodeCategory) {
            this.treeNodeCategory = treeNodeCategory;
            return this;
        }
        public Integer getTreeNodeCategory() {
            return this.treeNodeCategory;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoModifier extends TeaModel {
        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>21313112</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListInstancesResponseBodyPageResultDataNodeInfoModifier build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoModifier self = new ListInstancesResponseBodyPageResultDataNodeInfoModifier();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoModifier setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoModifier setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList extends TeaModel {
        /**
         * <p>The tag ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("TagId")
        public Long tagId;

        /**
         * <p>The task tag name.</p>
         * 
         * <strong>example:</strong>
         * <p>Key task</p>
         */
        @NameInMap("TaskTagName")
        public String taskTagName;

        public static ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList self = new ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList setTagId(Long tagId) {
            this.tagId = tagId;
            return this;
        }
        public Long getTagId() {
            return this.tagId;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList setTaskTagName(String taskTagName) {
            this.taskTagName = taskTagName;
            return this;
        }
        public String getTaskTagName() {
            return this.taskTagName;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoOwnerList extends TeaModel {
        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>21313112</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListInstancesResponseBodyPageResultDataNodeInfoOwnerList build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoOwnerList self = new ListInstancesResponseBodyPageResultDataNodeInfoOwnerList();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoOwnerList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoOwnerList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO extends TeaModel {
        /**
         * <p>The project mode.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("ModeEnum")
        public String modeEnum;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The Chinese project name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample project</p>
         */
        @NameInMap("ProjectNameCn")
        public String projectNameCn;

        /**
         * <p>The project type.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("ProjectType")
        public String projectType;

        public static ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO self = new ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO setModeEnum(String modeEnum) {
            this.modeEnum = modeEnum;
            return this;
        }
        public String getModeEnum() {
            return this.modeEnum;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO setProjectNameCn(String projectNameCn) {
            this.projectNameCn = projectNameCn;
            return this;
        }
        public String getProjectNameCn() {
            return this.projectNameCn;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO setProjectType(String projectType) {
            this.projectType = projectType;
            return this;
        }
        public String getProjectType() {
            return this.projectType;
        }

    }

    public static class ListInstancesResponseBodyPageResultDataNodeInfo extends TeaModel {
        /**
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>The resource group information.</p>
         */
        @NameInMap("BriefResourceGroupDto")
        public ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto briefResourceGroupDto;

        /**
         * <p>The configured resource group information.</p>
         */
        @NameInMap("ConfigBriefResourceGroupDto")
        public ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto configBriefResourceGroupDto;

        /**
         * <p>The creation time in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-05-30 16:47:13</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The creator of the node.</p>
         */
        @NameInMap("Creator")
        public ListInstancesResponseBodyPageResultDataNodeInfoCreator creator;

        /**
         * <p>The description of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The directory configuration.</p>
         */
        @NameInMap("DirectoryConfig")
        public ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig directoryConfig;

        /**
         * <p>Specifies whether dry-run mode is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DryRun")
        public Boolean dryRun;

        /**
         * <p>The source of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCES</p>
         */
        @NameInMap("From")
        public String from;

        /**
         * <p>Specifies whether the development environment is available.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasDev")
        public Boolean hasDev;

        /**
         * <p>Specifies whether the production environment is available.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasProd")
        public Boolean hasProd;

        /**
         * <p>HTTP path</p>
         * 
         * <strong>example:</strong>
         * <p>/api/example</p>
         */
        @NameInMap("HttpPath")
        public String httpPath;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>n_132331</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The last modified time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-05-30 16:47:13</p>
         */
        @NameInMap("LastModifiedTime")
        public String lastModifiedTime;

        /**
         * <p>The modifier.</p>
         */
        @NameInMap("Modifier")
        public ListInstancesResponseBodyPageResultDataNodeInfoModifier modifier;

        /**
         * <p>The name of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>xx test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The task tag list.</p>
         */
        @NameInMap("NodeTaskTagList")
        public java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList> nodeTaskTagList;

        /**
         * <p>The output table information.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;project.schema.table&quot;]</p>
         */
        @NameInMap("OutputTables")
        public java.util.List<String> outputTables;

        /**
         * <p>The owner.</p>
         */
        @NameInMap("OwnerList")
        public java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoOwnerList> ownerList;

        /**
         * <p>The priorities. Valid values:</p>
         * <ul>
         * <li>HIGHEST</li>
         * <li>HIGH</li>
         * <li>MIDDLE</li>
         * <li>LOW</li>
         * <li>LOWEST</li>
         * </ul>
         */
        @NameInMap("PriorityList")
        public java.util.List<String> priorityList;

        /**
         * <p>The processing method.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;SQL&quot;]</p>
         */
        @NameInMap("ProcessWays")
        public java.util.List<String> processWays;

        /**
         * <p>The project information.</p>
         */
        @NameInMap("ProjectDTO")
        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO projectDTO;

        /**
         * <p>The resource groups used for running the node.</p>
         */
        @NameInMap("ResourceGroupList")
        public java.util.List<String> resourceGroupList;

        /**
         * <p>Specifies whether scheduling is paused.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SchedulePaused")
        public Boolean schedulePaused;

        /**
         * <p>The scheduling period.</p>
         */
        @NameInMap("SchedulePeriodList")
        public java.util.List<String> schedulePeriodList;

        /**
         * <p>The source systems.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ODPS&quot;]</p>
         */
        @NameInMap("SourceSystems")
        public java.util.List<String> sourceSystems;

        /**
         * <p>The sub-business types. Valid values:</p>
         * <ul>
         * <li>MAX_COMPUTE_SQL</li>
         * <li>HIVE_SQL</li>
         * <li>SHELL</li>
         * <li>PYTHON</li>
         * <li>ONE_SERVICE_SQL</li>
         * <li>DATABASE_SQL</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SHELL</p>
         */
        @NameInMap("SubDetailType")
        public String subDetailType;

        /**
         * <p>The tag information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;originalTaskTag&quot;:&quot;mode=NORMAL&quot;}</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The task group.</p>
         * 
         * <strong>example:</strong>
         * <p>Default task group</p>
         */
        @NameInMap("TaskGroup")
        public String taskGroup;

        /**
         * <p>The task tag ID list.</p>
         * 
         * <strong>example:</strong>
         * <p>[123]</p>
         */
        @NameInMap("TaskTagIdList")
        public java.util.List<Long> taskTagIdList;

        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        @NameInMap("Tenant")
        public Long tenant;

        /**
         * <p>The business type of the node. Valid values:</p>
         * <ul>
         * <li>SCRIPT: script</li>
         * <li>LOGICAL_TABLE: logical table</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCES</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListInstancesResponseBodyPageResultDataNodeInfo build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultDataNodeInfo self = new ListInstancesResponseBodyPageResultDataNodeInfo();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setBriefResourceGroupDto(ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto briefResourceGroupDto) {
            this.briefResourceGroupDto = briefResourceGroupDto;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoBriefResourceGroupDto getBriefResourceGroupDto() {
            return this.briefResourceGroupDto;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setConfigBriefResourceGroupDto(ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto configBriefResourceGroupDto) {
            this.configBriefResourceGroupDto = configBriefResourceGroupDto;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoConfigBriefResourceGroupDto getConfigBriefResourceGroupDto() {
            return this.configBriefResourceGroupDto;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setCreator(ListInstancesResponseBodyPageResultDataNodeInfoCreator creator) {
            this.creator = creator;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoCreator getCreator() {
            return this.creator;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setDirectoryConfig(ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig directoryConfig) {
            this.directoryConfig = directoryConfig;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoDirectoryConfig getDirectoryConfig() {
            return this.directoryConfig;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setDryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }
        public Boolean getDryRun() {
            return this.dryRun;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setFrom(String from) {
            this.from = from;
            return this;
        }
        public String getFrom() {
            return this.from;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setHasDev(Boolean hasDev) {
            this.hasDev = hasDev;
            return this;
        }
        public Boolean getHasDev() {
            return this.hasDev;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setHasProd(Boolean hasProd) {
            this.hasProd = hasProd;
            return this;
        }
        public Boolean getHasProd() {
            return this.hasProd;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setHttpPath(String httpPath) {
            this.httpPath = httpPath;
            return this;
        }
        public String getHttpPath() {
            return this.httpPath;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setLastModifiedTime(String lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public String getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setModifier(ListInstancesResponseBodyPageResultDataNodeInfoModifier modifier) {
            this.modifier = modifier;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoModifier getModifier() {
            return this.modifier;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setNodeTaskTagList(java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList> nodeTaskTagList) {
            this.nodeTaskTagList = nodeTaskTagList;
            return this;
        }
        public java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoNodeTaskTagList> getNodeTaskTagList() {
            return this.nodeTaskTagList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setOutputTables(java.util.List<String> outputTables) {
            this.outputTables = outputTables;
            return this;
        }
        public java.util.List<String> getOutputTables() {
            return this.outputTables;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setOwnerList(java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoOwnerList> ownerList) {
            this.ownerList = ownerList;
            return this;
        }
        public java.util.List<ListInstancesResponseBodyPageResultDataNodeInfoOwnerList> getOwnerList() {
            return this.ownerList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setPriorityList(java.util.List<String> priorityList) {
            this.priorityList = priorityList;
            return this;
        }
        public java.util.List<String> getPriorityList() {
            return this.priorityList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setProcessWays(java.util.List<String> processWays) {
            this.processWays = processWays;
            return this;
        }
        public java.util.List<String> getProcessWays() {
            return this.processWays;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setProjectDTO(ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO projectDTO) {
            this.projectDTO = projectDTO;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfoProjectDTO getProjectDTO() {
            return this.projectDTO;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setResourceGroupList(java.util.List<String> resourceGroupList) {
            this.resourceGroupList = resourceGroupList;
            return this;
        }
        public java.util.List<String> getResourceGroupList() {
            return this.resourceGroupList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setSchedulePaused(Boolean schedulePaused) {
            this.schedulePaused = schedulePaused;
            return this;
        }
        public Boolean getSchedulePaused() {
            return this.schedulePaused;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setSchedulePeriodList(java.util.List<String> schedulePeriodList) {
            this.schedulePeriodList = schedulePeriodList;
            return this;
        }
        public java.util.List<String> getSchedulePeriodList() {
            return this.schedulePeriodList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setSourceSystems(java.util.List<String> sourceSystems) {
            this.sourceSystems = sourceSystems;
            return this;
        }
        public java.util.List<String> getSourceSystems() {
            return this.sourceSystems;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setSubDetailType(String subDetailType) {
            this.subDetailType = subDetailType;
            return this;
        }
        public String getSubDetailType() {
            return this.subDetailType;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setTaskGroup(String taskGroup) {
            this.taskGroup = taskGroup;
            return this;
        }
        public String getTaskGroup() {
            return this.taskGroup;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setTaskTagIdList(java.util.List<Long> taskTagIdList) {
            this.taskTagIdList = taskTagIdList;
            return this;
        }
        public java.util.List<Long> getTaskTagIdList() {
            return this.taskTagIdList;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setTenant(Long tenant) {
            this.tenant = tenant;
            return this;
        }
        public Long getTenant() {
            return this.tenant;
        }

        public ListInstancesResponseBodyPageResultDataNodeInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListInstancesResponseBodyPageResultData extends TeaModel {
        /**
         * <p>The number of automatic retries by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AutoRetryTimes")
        public Integer autoRetryTimes;

        /**
         * <p>The name of the baseline to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;基线A&quot;]</p>
         */
        @NameInMap("BelongBaselineName")
        public java.util.List<String> belongBaselineName;

        /**
         * <p>The business date. The format is YYYY-MM-DD.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-05-30</p>
         */
        @NameInMap("BizDate")
        public String bizDate;

        /**
         * <p>The scheduled time. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-05-30 16:47:13</p>
         */
        @NameInMap("DueTime")
        public String dueTime;

        /**
         * <p>The execution duration, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60s</p>
         */
        @NameInMap("Duration")
        public String duration;

        /**
         * <p>The execution end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1767323105000</p>
         */
        @NameInMap("EndExecuteTime")
        public Long endExecuteTime;

        /**
         * <p>The node extension information, which includes specific information for instances of different business systems, such as the file ID of a pipeline, whether a logical table is a hierarchy dimension, mid node information, and the instance output name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;originalTaskTag&quot;:&quot;fileId=7879062140670328&quot;,&quot;env&quot;:&quot;prod&quot;,&quot;sop_output_name&quot;:[&quot;yn08zs2l6ak86ie53asam81k82cgm3x3&quot;],&quot;fileId&quot;:&quot;7879062140670328&quot;}</p>
         */
        @NameInMap("ExtendInfo")
        public String extendInfo;

        /**
         * <p>Indicates whether a related baseline exists.</p>
         */
        @NameInMap("HasRelatedBaseline")
        public Boolean hasRelatedBaseline;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>t_23231</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>Indicates whether the instance is a daily instance in a non-scheduling period.</p>
         */
        @NameInMap("InNonSchedulePeriod")
        public Boolean inNonSchedulePeriod;

        /**
         * <p>The sequence number of the hourly or minutely instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Index")
        public Integer index;

        /**
         * <p>The node details.</p>
         */
        @NameInMap("NodeInfo")
        public ListInstancesResponseBodyPageResultDataNodeInfo nodeInfo;

        /**
         * <p>The number of retries, which is equal to the number of runs minus one.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RetryTimes")
        public Integer retryTimes;

        /**
         * <p>Indicates whether the instance is scheduled within a scheduling period. The elements are true or false strings.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;true&quot;]</p>
         */
        @NameInMap("ScheduleInPeriod")
        public java.util.List<String> scheduleInPeriod;

        /**
         * <p>The execution start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1767323045000</p>
         */
        @NameInMap("StartExecuteTime")
        public Long startExecuteTime;

        /**
         * <p>The instance status.</p>
         */
        @NameInMap("StatusList")
        public java.util.List<String> statusList;

        /**
         * <p>The type of the instance, such as data backfill, periodic, or manual.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListInstancesResponseBodyPageResultData build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResultData self = new ListInstancesResponseBodyPageResultData();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResultData setAutoRetryTimes(Integer autoRetryTimes) {
            this.autoRetryTimes = autoRetryTimes;
            return this;
        }
        public Integer getAutoRetryTimes() {
            return this.autoRetryTimes;
        }

        public ListInstancesResponseBodyPageResultData setBelongBaselineName(java.util.List<String> belongBaselineName) {
            this.belongBaselineName = belongBaselineName;
            return this;
        }
        public java.util.List<String> getBelongBaselineName() {
            return this.belongBaselineName;
        }

        public ListInstancesResponseBodyPageResultData setBizDate(String bizDate) {
            this.bizDate = bizDate;
            return this;
        }
        public String getBizDate() {
            return this.bizDate;
        }

        public ListInstancesResponseBodyPageResultData setDueTime(String dueTime) {
            this.dueTime = dueTime;
            return this;
        }
        public String getDueTime() {
            return this.dueTime;
        }

        public ListInstancesResponseBodyPageResultData setDuration(String duration) {
            this.duration = duration;
            return this;
        }
        public String getDuration() {
            return this.duration;
        }

        public ListInstancesResponseBodyPageResultData setEndExecuteTime(Long endExecuteTime) {
            this.endExecuteTime = endExecuteTime;
            return this;
        }
        public Long getEndExecuteTime() {
            return this.endExecuteTime;
        }

        public ListInstancesResponseBodyPageResultData setExtendInfo(String extendInfo) {
            this.extendInfo = extendInfo;
            return this;
        }
        public String getExtendInfo() {
            return this.extendInfo;
        }

        public ListInstancesResponseBodyPageResultData setHasRelatedBaseline(Boolean hasRelatedBaseline) {
            this.hasRelatedBaseline = hasRelatedBaseline;
            return this;
        }
        public Boolean getHasRelatedBaseline() {
            return this.hasRelatedBaseline;
        }

        public ListInstancesResponseBodyPageResultData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListInstancesResponseBodyPageResultData setInNonSchedulePeriod(Boolean inNonSchedulePeriod) {
            this.inNonSchedulePeriod = inNonSchedulePeriod;
            return this;
        }
        public Boolean getInNonSchedulePeriod() {
            return this.inNonSchedulePeriod;
        }

        public ListInstancesResponseBodyPageResultData setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public ListInstancesResponseBodyPageResultData setNodeInfo(ListInstancesResponseBodyPageResultDataNodeInfo nodeInfo) {
            this.nodeInfo = nodeInfo;
            return this;
        }
        public ListInstancesResponseBodyPageResultDataNodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        public ListInstancesResponseBodyPageResultData setRetryTimes(Integer retryTimes) {
            this.retryTimes = retryTimes;
            return this;
        }
        public Integer getRetryTimes() {
            return this.retryTimes;
        }

        public ListInstancesResponseBodyPageResultData setScheduleInPeriod(java.util.List<String> scheduleInPeriod) {
            this.scheduleInPeriod = scheduleInPeriod;
            return this;
        }
        public java.util.List<String> getScheduleInPeriod() {
            return this.scheduleInPeriod;
        }

        public ListInstancesResponseBodyPageResultData setStartExecuteTime(Long startExecuteTime) {
            this.startExecuteTime = startExecuteTime;
            return this;
        }
        public Long getStartExecuteTime() {
            return this.startExecuteTime;
        }

        public ListInstancesResponseBodyPageResultData setStatusList(java.util.List<String> statusList) {
            this.statusList = statusList;
            return this;
        }
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

        public ListInstancesResponseBodyPageResultData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListInstancesResponseBodyPageResult extends TeaModel {
        /**
         * <p>The paginated records.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListInstancesResponseBodyPageResultData> data;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>107</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListInstancesResponseBodyPageResult build(java.util.Map<String, ?> map) throws Exception {
            ListInstancesResponseBodyPageResult self = new ListInstancesResponseBodyPageResult();
            return TeaModel.build(map, self);
        }

        public ListInstancesResponseBodyPageResult setData(java.util.List<ListInstancesResponseBodyPageResultData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListInstancesResponseBodyPageResultData> getData() {
            return this.data;
        }

        public ListInstancesResponseBodyPageResult setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
