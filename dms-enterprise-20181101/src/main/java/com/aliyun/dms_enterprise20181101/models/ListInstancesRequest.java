// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListInstancesRequest extends TeaModel {
    /**
     * <p>The database type. For valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("DbType")
    public String dbType;

    /**
     * <p>The environment type. Valid values:</p>
     * <ul>
     * <li><strong>product</strong>: production environment</li>
     * <li><strong>dev</strong>: development environment</li>
     * <li><strong>pre</strong>: pre-release environment</li>
     * <li><strong>test</strong>: test environment</li>
     * <li><strong>sit</strong>: SIT environment</li>
     * <li><strong>uat</strong>: UAT environment</li>
     * <li><strong>pet</strong>: stress testing environment</li>
     * <li><strong>stag</strong>: STAG environment</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>product</p>
     */
    @NameInMap("EnvType")
    public String envType;

    /**
     * <p>The instance source. Valid values:</p>
     * <ul>
     * <li><strong>PUBLIC_OWN</strong>: self-managed instance on the Internet</li>
     * <li><strong>RDS</strong>: ApsaraDB RDS instance</li>
     * <li><strong>ECS_OWN</strong>: self-managed instance on an ECS instance</li>
     * <li><strong>VPC_IDC</strong>: self-managed instance in a VPC-connected IDC</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("InstanceSource")
    public String instanceSource;

    /**
     * <p>The instance status. Valid values:</p>
     * <ul>
     * <li><strong>NORMAL</strong>: normal</li>
     * <li><strong>DISABLE</strong>: disabled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NORMAL</p>
     */
    @NameInMap("InstanceState")
    public String instanceState;

    /**
     * <p>The network type of the instance. Valid values:</p>
     * <ul>
     * <li><strong>CLASSIC</strong>: classic network</li>
     * <li><strong>VPC</strong>: VPC</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>VPC</p>
     */
    @NameInMap("NetType")
    public String netType;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. The value cannot exceed 100.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The Alibaba Cloud account UID of the user who calls the API.</p>
     * 
     * <strong>example:</strong>
     * <p>21400447956867****</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The search keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>Specifies whether to filter instances by security hosting status. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Only instances with security hosting enabled are returned.</li>
     * <li><strong>false</strong>: Only instances with security hosting disabled are returned.</li>
     * <li>Not specified: Instances are not filtered by security hosting status.</li>
     * </ul>
     */
    @NameInMap("SellTrust")
    public Boolean sellTrust;

    /**
     * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> operation to obtain the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesRequest self = new ListInstancesRequest();
        return TeaModel.build(map, self);
    }

    public ListInstancesRequest setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }
    public String getDbType() {
        return this.dbType;
    }

    public ListInstancesRequest setEnvType(String envType) {
        this.envType = envType;
        return this;
    }
    public String getEnvType() {
        return this.envType;
    }

    public ListInstancesRequest setInstanceSource(String instanceSource) {
        this.instanceSource = instanceSource;
        return this;
    }
    public String getInstanceSource() {
        return this.instanceSource;
    }

    public ListInstancesRequest setInstanceState(String instanceState) {
        this.instanceState = instanceState;
        return this;
    }
    public String getInstanceState() {
        return this.instanceState;
    }

    public ListInstancesRequest setNetType(String netType) {
        this.netType = netType;
        return this;
    }
    public String getNetType() {
        return this.netType;
    }

    public ListInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListInstancesRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public ListInstancesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListInstancesRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public ListInstancesRequest setSellTrust(Boolean sellTrust) {
        this.sellTrust = sellTrust;
        return this;
    }
    public Boolean getSellTrust() {
        return this.sellTrust;
    }

    public ListInstancesRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
