// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasInstancesRequest extends TeaModel {
    /**
     * <p>The access method of the instance. Valid values:</p>
     * <ul>
     * <li>ATTACH: Automatic access.</li>
     * <li>MANUAL: Manual access.</li>
     * <li>ACK: ACK access.</li>
     * <li>SAE: SAE access.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("AccessMethod")
    public String accessMethod;

    /**
     * <p>The version of the RASP agent.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.1</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>The application ID.</p>
     * 
     * <strong>example:</strong>
     * <p>67e283ee866f097cf07d07bf</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>Specifies whether to query only instances that have triggered circuit breaking for protection. If you set this parameter to true, only instances with circuit breaking triggered are returned. If you set this parameter to false or do not specify this parameter, instances are not filtered by circuit breaking status.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CircuitSwitch")
    public Boolean circuitSwitch;

    /**
     * <p>The list of host IDs.</p>
     */
    @NameInMap("HostIdList")
    public java.util.List<String> hostIdList;

    /**
     * <p>The hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>myhost</p>
     */
    @NameInMap("HostName")
    public String hostName;

    /**
     * <p>The compatibility parameter. This parameter does not take effect. Use HostName instead.</p>
     * 
     * <strong>example:</strong>
     * <p>myhost</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>172.20.80.18</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The page number to query. Pages start from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The programming language used by the application. Valid values:</p>
     * <ul>
     * <li>java: Java.</li>
     * <li>nodejs: Node.js.</li>
     * <li>php: PHP.</li>
     * <li>python: Python.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>php</p>
     */
    @NameInMap("RaspType")
    public String raspType;

    /**
     * <p>The authorization status of the instance. Valid values:</p>
     * <ul>
     * <li>0: Authorized.</li>
     * <li>1: Unauthorized.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SaleValidity")
    public Integer saleValidity;

    /**
     * <p>The instance status. Valid values:</p>
     * <ul>
     * <li>online: Online.</li>
     * <li>offline: Offline.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>online</p>
     */
    @NameInMap("State")
    public String state;

    public static DescribeSasInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasInstancesRequest self = new DescribeSasInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasInstancesRequest setAccessMethod(String accessMethod) {
        this.accessMethod = accessMethod;
        return this;
    }
    public String getAccessMethod() {
        return this.accessMethod;
    }

    public DescribeSasInstancesRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public DescribeSasInstancesRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public DescribeSasInstancesRequest setCircuitSwitch(Boolean circuitSwitch) {
        this.circuitSwitch = circuitSwitch;
        return this;
    }
    public Boolean getCircuitSwitch() {
        return this.circuitSwitch;
    }

    public DescribeSasInstancesRequest setHostIdList(java.util.List<String> hostIdList) {
        this.hostIdList = hostIdList;
        return this;
    }
    public java.util.List<String> getHostIdList() {
        return this.hostIdList;
    }

    public DescribeSasInstancesRequest setHostName(String hostName) {
        this.hostName = hostName;
        return this;
    }
    public String getHostName() {
        return this.hostName;
    }

    public DescribeSasInstancesRequest setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public DescribeSasInstancesRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public DescribeSasInstancesRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSasInstancesRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeSasInstancesRequest setRaspType(String raspType) {
        this.raspType = raspType;
        return this;
    }
    public String getRaspType() {
        return this.raspType;
    }

    public DescribeSasInstancesRequest setSaleValidity(Integer saleValidity) {
        this.saleValidity = saleValidity;
        return this;
    }
    public Integer getSaleValidity() {
        return this.saleValidity;
    }

    public DescribeSasInstancesRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
