// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCheckCountStatisticResponseBody extends TeaModel {
    /**
     * <p>The list of statistical results for risk items.</p>
     */
    @NameInMap("CheckCountStatisticDTO")
    public GetCheckCountStatisticResponseBodyCheckCountStatisticDTO checkCountStatisticDTO;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>20456DD5-5CBF-5015-9173-12CA4246B***</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetCheckCountStatisticResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCheckCountStatisticResponseBody self = new GetCheckCountStatisticResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCheckCountStatisticResponseBody setCheckCountStatisticDTO(GetCheckCountStatisticResponseBodyCheckCountStatisticDTO checkCountStatisticDTO) {
        this.checkCountStatisticDTO = checkCountStatisticDTO;
        return this;
    }
    public GetCheckCountStatisticResponseBodyCheckCountStatisticDTO getCheckCountStatisticDTO() {
        return this.checkCountStatisticDTO;
    }

    public GetCheckCountStatisticResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems extends TeaModel {
        /**
         * <p>The display name of the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable public network access</p>
         */
        @NameInMap("CheckShowName")
        public String checkShowName;

        /**
         * <p>The number of CPU cores of the server instance.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Cores")
        public Integer cores;

        /**
         * <p>The instance ID of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>i-wz9bpxyu6t74qn9g****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>launch-advisor-2021****</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The subtype of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceSubType")
        public Integer instanceSubType;

        /**
         * <p>The asset subtype of the cloud service. Valid values:</p>
         * <ul>
         * <li>If <strong>InstanceType</strong> is set to <strong>ECS</strong>, valid values:<ul>
         * <li><strong>INSTANCE</strong></li>
         * <li><strong>DISK</strong></li>
         * <li><strong>SECURITY_GROUP</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>ACR</strong>, valid values:<ul>
         * <li><strong>REPOSITORY_ENTERPRISE</strong></li>
         * <li><strong>REPOSITORY_PERSON</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>RAM</strong>, valid values:<ul>
         * <li><strong>ALIAS</strong></li>
         * <li><strong>USER</strong></li>
         * <li><strong>POLICY</strong></li>
         * <li><strong>GROUP</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>WAF</strong>, valid values:<ul>
         * <li><strong>DOMAIN</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to other values, valid values:<ul>
         * <li><strong>INSTANCE</strong></li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INSTANCE</p>
         */
        @NameInMap("InstanceSubTypeName")
        public String instanceSubTypeName;

        /**
         * <p>The asset type. Valid values:  </p>
         * <ul>
         * <li><strong>0</strong>: Cloud server</li>
         * <li><strong>1</strong>: load balancing</li>
         * <li><strong>2</strong>: NAT gateway</li>
         * <li><strong>3</strong>: ApsaraDB RDS database</li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB database</li>
         * <li><strong>5</strong>: ApsaraDB for Redis database</li>
         * <li><strong>6</strong>: Container image</li>
         * <li><strong>7</strong>: Container</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceType")
        public Integer instanceType;

        /**
         * <p>The asset type of the cloud service. Valid values:</p>
         * <ul>
         * <li><strong>ECS</strong>: Elastic Compute Service (ECS)</li>
         * <li><strong>SLB</strong>: Server Load Balancer (SLB)</li>
         * <li><strong>RDS</strong>: ApsaraDB RDS</li>
         * <li><strong>MONGODB</strong>: ApsaraDB for MongoDB</li>
         * <li><strong>KVSTORE</strong>: ApsaraDB for Redis</li>
         * <li><strong>ACR</strong>: Container Registry</li>
         * <li><strong>CSK</strong>: Container Service for Kubernetes</li>
         * <li><strong>VPC</strong>: Virtual Private Cloud</li>
         * <li><strong>ACTIONTRAIL</strong>: ActionTrail</li>
         * <li><strong>CDN</strong>: Content Delivery Network</li>
         * <li><strong>CAS</strong>: Certificate Management Service (formerly SSL Certificates Service)</li>
         * <li><strong>RDC</strong>: Apsara DevOps</li>
         * <li><strong>RAM</strong>: Resource Access Management</li>
         * <li><strong>DDOS</strong>: Anti-DDoS</li>
         * <li><strong>WAF</strong>: Web Application Firewall</li>
         * <li><strong>OSS</strong>: Object Storage Service</li>
         * <li><strong>POLARDB</strong>: PolarDB</li>
         * <li><strong>POSTGRESQL</strong>: PostgreSQL</li>
         * <li><strong>MSE</strong>: Microservices Engine</li>
         * <li><strong>NAS</strong>: Apsara File Storage NAS</li>
         * <li><strong>SDDP</strong>: Sensitive Data Discovery and Protection</li>
         * <li><strong>EIP</strong>: Elastic IP Address</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("InstanceTypeName")
        public String instanceTypeName;

        /**
         * <p>The public IP address of the server instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.XX.XX</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address of the server instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.XX.XX</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The kernel version of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>linux</p>
         */
        @NameInMap("Os")
        public String os;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The number of risks.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("RiskCount")
        public Integer riskCount;

        /**
         * <p>The UUID of the server instance.</p>
         * 
         * <strong>example:</strong>
         * <p>c9107c04-942f-40c1-981a-f1c1****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The cloud service provider. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Alibaba Cloud</li>
         * <li><strong>3</strong>: Tencent Cloud</li>
         * <li><strong>4</strong>: Huawei Cloud</li>
         * <li><strong>5</strong>: Microsoft Azure</li>
         * <li><strong>7</strong>: Amazon Web Services (AWS)</li>
         * <li><strong>14</strong>: Volcengine</li>
         * <li><strong>16</strong>: Google Cloud</li>
         * <li><strong>17</strong>: CTyun</li>
         * <li><strong>18</strong>: Baidu Cloud</li>
         * <li><strong>19</strong>: UCloud</li>
         * <li><strong>20</strong>: Kingsoft Cloud</li>
         * <li><strong>21</strong>: Oracle Cloud</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        /**
         * <p>The name of the cloud service provider.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        @NameInMap("VendorShowName")
        public String vendorShowName;

        /**
         * <p>The ID of the VPC to which the server instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf60agqq65bs98zoo****</p>
         */
        @NameInMap("VpcInstanceId")
        public String vpcInstanceId;

        public static GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems build(java.util.Map<String, ?> map) throws Exception {
            GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems self = new GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems();
            return TeaModel.build(map, self);
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setCheckShowName(String checkShowName) {
            this.checkShowName = checkShowName;
            return this;
        }
        public String getCheckShowName() {
            return this.checkShowName;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setCores(Integer cores) {
            this.cores = cores;
            return this;
        }
        public Integer getCores() {
            return this.cores;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceSubType(Integer instanceSubType) {
            this.instanceSubType = instanceSubType;
            return this;
        }
        public Integer getInstanceSubType() {
            return this.instanceSubType;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceSubTypeName(String instanceSubTypeName) {
            this.instanceSubTypeName = instanceSubTypeName;
            return this;
        }
        public String getInstanceSubTypeName() {
            return this.instanceSubTypeName;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceType(Integer instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public Integer getInstanceType() {
            return this.instanceType;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInstanceTypeName(String instanceTypeName) {
            this.instanceTypeName = instanceTypeName;
            return this;
        }
        public String getInstanceTypeName() {
            return this.instanceTypeName;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setOs(String os) {
            this.os = os;
            return this;
        }
        public String getOs() {
            return this.os;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setRiskCount(Integer riskCount) {
            this.riskCount = riskCount;
            return this;
        }
        public Integer getRiskCount() {
            return this.riskCount;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setVendorShowName(String vendorShowName) {
            this.vendorShowName = vendorShowName;
            return this;
        }
        public String getVendorShowName() {
            return this.vendorShowName;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems setVpcInstanceId(String vpcInstanceId) {
            this.vpcInstanceId = vpcInstanceId;
            return this;
        }
        public String getVpcInstanceId() {
            return this.vpcInstanceId;
        }

    }

    public static class GetCheckCountStatisticResponseBodyCheckCountStatisticDTO extends TeaModel {
        /**
         * <p>The statistical results for risk items.</p>
         */
        @NameInMap("CheckCountStatisticItems")
        public java.util.List<GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems> checkCountStatisticItems;

        /**
         * <p>The data statistics type. Valid values:</p>
         * <ul>
         * <li><strong>user</strong>: The top 5 over-authorized users.</li>
         * <li><strong>role</strong>: The top 5 over-authorized roles.</li>
         * <li><strong>instance</strong>: The top 5 risky cloud services.</li>
         * <li><strong>host</strong>: The top 5 servers with baseline risks.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>instance</p>
         */
        @NameInMap("StatisticType")
        public String statisticType;

        public static GetCheckCountStatisticResponseBodyCheckCountStatisticDTO build(java.util.Map<String, ?> map) throws Exception {
            GetCheckCountStatisticResponseBodyCheckCountStatisticDTO self = new GetCheckCountStatisticResponseBodyCheckCountStatisticDTO();
            return TeaModel.build(map, self);
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTO setCheckCountStatisticItems(java.util.List<GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems> checkCountStatisticItems) {
            this.checkCountStatisticItems = checkCountStatisticItems;
            return this;
        }
        public java.util.List<GetCheckCountStatisticResponseBodyCheckCountStatisticDTOCheckCountStatisticItems> getCheckCountStatisticItems() {
            return this.checkCountStatisticItems;
        }

        public GetCheckCountStatisticResponseBodyCheckCountStatisticDTO setStatisticType(String statisticType) {
            this.statisticType = statisticType;
            return this;
        }
        public String getStatisticType() {
            return this.statisticType;
        }

    }

}
