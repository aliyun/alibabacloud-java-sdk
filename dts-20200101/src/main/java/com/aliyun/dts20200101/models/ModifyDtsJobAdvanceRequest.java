// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class ModifyDtsJobAdvanceRequest extends TeaModel {
    /**
     * <p>Ensures the idempotence of the request. You can generate a parameter value from your client to ensure that the value is unique across different requests. <strong>ClientToken</strong> supports only ASCII characters and can be up to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>0c593ea1-3bea-11e9-b96b-88e9fe63****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform full data migration or initial full data synchronization. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DataInitialization")
    public Boolean dataInitialization;

    /**
     * <p>Specifies whether to perform incremental data migration or synchronization. Valid values:</p>
     * <ul>
     * <li><strong>false</strong>: No.</li>
     * <li><strong>true</strong>: Yes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DataSynchronization")
    public Boolean dataSynchronization;

    /**
     * <p>The modified synchronization objects. The value is a JSON string. For more information about the definition, see <a href="https://help.aliyun.com/document_detail/209545.html">Objects for data migration, synchronization, and change tracking</a>.</p>
     * <ul>
     * <li>The original DbList is overwritten by the new DbList. Make sure that the new DbList contains all the objects to be synchronized. Otherwise, synchronization objects may be lost. Proceed with caution.</li>
     * <li>We recommend that you call the <a href="https://help.aliyun.com/document_detail/208925.html">DescribeDtsJobDetail</a> operation to query the current synchronization objects in advance, and then specify the modified synchronization objects based on your business requirements. For example, if the current objects are Table A and Table B, and you want to add Table C, you must specify Table A, Table B, and Table C in this parameter.</li>
     * <li>The DbList parameter supports up to 1 MB of data.</li>
     * <li>If the DbList contains filter conditions, the total length of the DbList, including the filter conditions, can be up to 1 MB.</li>
     * <li>For distributed tasks, such as data migration or synchronization tasks whose source is PolarDB-X 1.0, the DbList is split based on physical table shards to generate multiple subtasks. The DbList of each subtask supports up to 1 MB of data.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dtstest&quot;:{&quot;name&quot;:&quot;dtstest&quot;,&quot;all&quot;:true}}</p>
     */
    @NameInMap("DbList")
    public java.util.Map<String, ?> dbList;

    /**
     * <p>The instance ID of the data synchronization instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dtsbi6e22ay243****</p>
     */
    @NameInMap("DtsInstanceId")
    public String dtsInstanceId;

    /**
     * <p>The ID of the synchronization task. You can call the <a href="https://help.aliyun.com/document_detail/209702.html">DescribeDtsJobs</a> operation to query the task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>fpx1149rw7p***</p>
     */
    @NameInMap("DtsJobId")
    public String dtsJobId;

    /**
     * <p>The ETL operator column reference. This is a dedicated field for T+1 business scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;configKeyMap&quot;: [
     *     {
     *       &quot;moduleCode&quot;: &quot;03&quot;,
     *       &quot;etlOperatorColumnReference&quot;: &quot;etlOperatorColumnReference&quot;,
     *       &quot;etlOperatorSetting&quot;: &quot;etlOperatorSetting&quot;
     *     },
     *     {
     *       &quot;moduleCode&quot;: &quot;07&quot;,
     *       &quot;etlOperatorColumnReference&quot;: &quot;etlOperatorColumnReference&quot;,
     *       &quot;etlOperatorSetting&quot;: &quot;etlOperatorSetting&quot;
     *     }
     *   ],
     *   &quot;amp.increment.replicator.compare.all.columns.enable&quot;: false,
     *   &quot;srcNetType&quot;: &quot;VPC&quot;,
     *   &quot;etlOperatorColumnReference&quot;: {
     *     &quot;MODIFY_TIME&quot;: [
     *       {
     *         &quot;datasynchron.test_timing_user_000&quot;: &quot;user_create_date&quot;
     *       },
     *       {
     *         &quot;datasynchron.test_timing_user_001&quot;: &quot;user_create_date&quot;
     *       },
     *       {
     *         &quot;datasynchron.test_timing_user_002&quot;: &quot;user_create_date&quot;
     *       },
     *       {
     *         &quot;datasynchron.test_timing_user_003&quot;: &quot;user_create_date&quot;
     *       }
     *     ]
     *   },
     *   &quot;destNetType&quot;: &quot;VPC&quot;,
     *   &quot;originalSrcDbInst&quot;: &quot;sg-sit-db2-primary.mysql.polardb.rds.aliyuncs.com&quot;,
     *   &quot;etlOperatorSetting&quot;: &quot;adb_time_travel&quot;,
     *   &quot;sjobUseJobTask&quot;: &quot;1&quot;,
     *   &quot;srcVpcNetMappingInst&quot;: &quot;172.19.XXX.XXX:4261&quot;,
     *   &quot;destVpcNetMappingInst&quot;: &quot;172.19.XXX.XXX:4260&quot;,
     *   &quot;useJobTask&quot;: &quot;1&quot;
     * }</p>
     */
    @NameInMap("EtlOperatorColumnReference")
    public String etlOperatorColumnReference;

    /**
     * <p>The OSS URL of the synchronization file.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://db-list-os-file.oss-cn-shanghai.aliyuncs.com/8e42_12185******43989">http://db-list-os-file.oss-cn-shanghai.aliyuncs.com/8e42_12185******43989</a>_************</p>
     */
    @NameInMap("FileOssUrl")
    public java.io.InputStream fileOssUrlObject;

    /**
     * <p>The name of the table to be filtered.</p>
     * 
     * <strong>example:</strong>
     * <p>testtable</p>
     */
    @NameInMap("FilterTableName")
    public String filterTableName;

    /**
     * <p>Specifies the method to modify the synchronization task. If you do not specify this parameter, the synchronization objects are modified by default. If you set this parameter to UPDATE_RESERVED, the reserved parameters are modified.</p>
     * 
     * <strong>example:</strong>
     * <p>UPDATE_RESERVED</p>
     */
    @NameInMap("ModifyTypeEnum")
    public String modifyTypeEnum;

    /**
     * <p>Specifies whether to restart the task immediately after the modification. Default value: false. A value of true indicates that the task is restarted immediately after the modification. This is allowed only when the task is in the running state.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("NeedRestart")
    public Boolean needRestart;

    /**
     * <p>The regular expression used to identify shadow temporary tables. The value must be a valid Java regular expression, cannot be empty, and can be up to 256 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>^#[a-zA-Z0-9_]+$</p>
     */
    @NameInMap("OnlineDdlShadowTableRule")
    public String onlineDdlShadowTableRule;

    /**
     * <p>The regular expression used to identify trash temporary tables. The validation rules are the same as those for the OnlineDdlShadowTableRule parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>^#[a-zA-Z0-9_]+$</p>
     */
    @NameInMap("OnlineDdlTrashTableRule")
    public String onlineDdlTrashTableRule;

    /**
     * <p>The region where the instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The reserved parameters of DTS. The update method is addition rather than overwrite. The format is a MAP JSON string. You can specify this parameter to implement special requirements, such as whether to automatically start the precheck. The usage is similar to the Reserve parameter. For more information, see <a href="https://help.aliyun.com/document_detail/273111.html">Reserve parameter description</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;definer&quot;: false,&quot;syncArchitecture&quot;: &quot;oneway&quot;,&quot;whitelist.dms.online.ddl.enable&quot;: false,&quot;destSSL&quot;: &quot;0&quot;,&quot;triggerMode&quot;: &quot;manual&quot;,&quot;sqlparser.dms.original.ddl&quot;: true,&quot;whitelist.ghost.online.ddl.enable&quot;: false,&quot;privilegeMigration&quot;: false,&quot;maxRetryTime&quot;: 43200,&quot;srcSSL&quot;: &quot;0&quot;,&quot;autoStartModulesAfterConfig&quot;: &quot;none&quot;}</p>
     */
    @NameInMap("Reserved")
    public String reserved;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzawhxxc****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>Specifies whether to enable the parsing of original DDL statements for DMS online DDL.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SqlparserDmsOriginalDdl")
    public Boolean sqlparserDmsOriginalDdl;

    /**
     * <p>Specifies whether to enable the parsing of original DDL statements for gh-ost online DDL.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SqlparserGhostOriginalDdl")
    public Boolean sqlparserGhostOriginalDdl;

    /**
     * <p>Specifies whether to perform schema migration or initial schema synchronization. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("StructureInitialization")
    public Boolean structureInitialization;

    /**
     * <p>Specifies the synchronization direction. Valid values:</p>
     * <ul>
     * <li><strong>Forward</strong>: Forward synchronization.</li>
     * <li><strong>Reverse</strong>: Reverse synchronization.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>Default value: <strong>Forward</strong>.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>This parameter is required only when the synchronization topology of the data synchronization instance is two-way synchronization.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Forward</p>
     */
    @NameInMap("SynchronizationDirection")
    public String synchronizationDirection;

    /**
     * <p>Specifies whether to enable the whitelist for DMS online DDL.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WhitelistDmsOnlineDdlEnable")
    public Boolean whitelistDmsOnlineDdlEnable;

    /**
     * <p>Specifies whether to enable the whitelist for gh-ost online DDL.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WhitelistGhostOnlineDdlEnable")
    public Boolean whitelistGhostOnlineDdlEnable;

    /**
     * <p>Specifies whether the node is a seamless integration (Zero-ETL) node. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ZeroEtlJob")
    public Boolean zeroEtlJob;

    public static ModifyDtsJobAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDtsJobAdvanceRequest self = new ModifyDtsJobAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDtsJobAdvanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyDtsJobAdvanceRequest setDataInitialization(Boolean dataInitialization) {
        this.dataInitialization = dataInitialization;
        return this;
    }
    public Boolean getDataInitialization() {
        return this.dataInitialization;
    }

    public ModifyDtsJobAdvanceRequest setDataSynchronization(Boolean dataSynchronization) {
        this.dataSynchronization = dataSynchronization;
        return this;
    }
    public Boolean getDataSynchronization() {
        return this.dataSynchronization;
    }

    public ModifyDtsJobAdvanceRequest setDbList(java.util.Map<String, ?> dbList) {
        this.dbList = dbList;
        return this;
    }
    public java.util.Map<String, ?> getDbList() {
        return this.dbList;
    }

    public ModifyDtsJobAdvanceRequest setDtsInstanceId(String dtsInstanceId) {
        this.dtsInstanceId = dtsInstanceId;
        return this;
    }
    public String getDtsInstanceId() {
        return this.dtsInstanceId;
    }

    public ModifyDtsJobAdvanceRequest setDtsJobId(String dtsJobId) {
        this.dtsJobId = dtsJobId;
        return this;
    }
    public String getDtsJobId() {
        return this.dtsJobId;
    }

    public ModifyDtsJobAdvanceRequest setEtlOperatorColumnReference(String etlOperatorColumnReference) {
        this.etlOperatorColumnReference = etlOperatorColumnReference;
        return this;
    }
    public String getEtlOperatorColumnReference() {
        return this.etlOperatorColumnReference;
    }

    public ModifyDtsJobAdvanceRequest setFileOssUrlObject(java.io.InputStream fileOssUrlObject) {
        this.fileOssUrlObject = fileOssUrlObject;
        return this;
    }
    public java.io.InputStream getFileOssUrlObject() {
        return this.fileOssUrlObject;
    }

    public ModifyDtsJobAdvanceRequest setFilterTableName(String filterTableName) {
        this.filterTableName = filterTableName;
        return this;
    }
    public String getFilterTableName() {
        return this.filterTableName;
    }

    public ModifyDtsJobAdvanceRequest setModifyTypeEnum(String modifyTypeEnum) {
        this.modifyTypeEnum = modifyTypeEnum;
        return this;
    }
    public String getModifyTypeEnum() {
        return this.modifyTypeEnum;
    }

    public ModifyDtsJobAdvanceRequest setNeedRestart(Boolean needRestart) {
        this.needRestart = needRestart;
        return this;
    }
    public Boolean getNeedRestart() {
        return this.needRestart;
    }

    public ModifyDtsJobAdvanceRequest setOnlineDdlShadowTableRule(String onlineDdlShadowTableRule) {
        this.onlineDdlShadowTableRule = onlineDdlShadowTableRule;
        return this;
    }
    public String getOnlineDdlShadowTableRule() {
        return this.onlineDdlShadowTableRule;
    }

    public ModifyDtsJobAdvanceRequest setOnlineDdlTrashTableRule(String onlineDdlTrashTableRule) {
        this.onlineDdlTrashTableRule = onlineDdlTrashTableRule;
        return this;
    }
    public String getOnlineDdlTrashTableRule() {
        return this.onlineDdlTrashTableRule;
    }

    public ModifyDtsJobAdvanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyDtsJobAdvanceRequest setReserved(String reserved) {
        this.reserved = reserved;
        return this;
    }
    public String getReserved() {
        return this.reserved;
    }

    public ModifyDtsJobAdvanceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyDtsJobAdvanceRequest setSqlparserDmsOriginalDdl(Boolean sqlparserDmsOriginalDdl) {
        this.sqlparserDmsOriginalDdl = sqlparserDmsOriginalDdl;
        return this;
    }
    public Boolean getSqlparserDmsOriginalDdl() {
        return this.sqlparserDmsOriginalDdl;
    }

    public ModifyDtsJobAdvanceRequest setSqlparserGhostOriginalDdl(Boolean sqlparserGhostOriginalDdl) {
        this.sqlparserGhostOriginalDdl = sqlparserGhostOriginalDdl;
        return this;
    }
    public Boolean getSqlparserGhostOriginalDdl() {
        return this.sqlparserGhostOriginalDdl;
    }

    public ModifyDtsJobAdvanceRequest setStructureInitialization(Boolean structureInitialization) {
        this.structureInitialization = structureInitialization;
        return this;
    }
    public Boolean getStructureInitialization() {
        return this.structureInitialization;
    }

    public ModifyDtsJobAdvanceRequest setSynchronizationDirection(String synchronizationDirection) {
        this.synchronizationDirection = synchronizationDirection;
        return this;
    }
    public String getSynchronizationDirection() {
        return this.synchronizationDirection;
    }

    public ModifyDtsJobAdvanceRequest setWhitelistDmsOnlineDdlEnable(Boolean whitelistDmsOnlineDdlEnable) {
        this.whitelistDmsOnlineDdlEnable = whitelistDmsOnlineDdlEnable;
        return this;
    }
    public Boolean getWhitelistDmsOnlineDdlEnable() {
        return this.whitelistDmsOnlineDdlEnable;
    }

    public ModifyDtsJobAdvanceRequest setWhitelistGhostOnlineDdlEnable(Boolean whitelistGhostOnlineDdlEnable) {
        this.whitelistGhostOnlineDdlEnable = whitelistGhostOnlineDdlEnable;
        return this;
    }
    public Boolean getWhitelistGhostOnlineDdlEnable() {
        return this.whitelistGhostOnlineDdlEnable;
    }

    public ModifyDtsJobAdvanceRequest setZeroEtlJob(Boolean zeroEtlJob) {
        this.zeroEtlJob = zeroEtlJob;
        return this;
    }
    public Boolean getZeroEtlJob() {
        return this.zeroEtlJob;
    }

}
