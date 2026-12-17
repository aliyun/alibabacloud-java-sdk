// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribePvtzStatisticsZoneOverviewRequest extends TeaModel {
    /**
     * <p>The supported language. Valid values:</p>
     * <ul>
     * <li>zh-CN: Chinese</li>
     * <li>en-US: English</li>
     * </ul>
     * <p>Default value: en-US.</p>
     * <blockquote>
     * <p>This parameter takes precedence over Lang.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can contain only ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>234534535432323...</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The statistics module.</p>
     * 
     * <strong>example:</strong>
     * <p>AUTHORITY</p>
     */
    @NameInMap("Module")
    public String module;

    /**
     * <p>The network parameters.</p>
     */
    @NameInMap("NetworkParams")
    public java.util.List<DescribePvtzStatisticsZoneOverviewRequestNetworkParams> networkParams;

    /**
     * <p>The statistical period.</p>
     * 
     * <strong>example:</strong>
     * <p>DAY
     * The statistical period (DAY, WEEK, MONTH)</p>
     */
    @NameInMap("OverviewPeriod")
    public String overviewPeriod;

    /**
     * <p>The service region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("ServerRegion")
    public String serverRegion;

    public static DescribePvtzStatisticsZoneOverviewRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePvtzStatisticsZoneOverviewRequest self = new DescribePvtzStatisticsZoneOverviewRequest();
        return TeaModel.build(map, self);
    }

    public DescribePvtzStatisticsZoneOverviewRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public DescribePvtzStatisticsZoneOverviewRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DescribePvtzStatisticsZoneOverviewRequest setModule(String module) {
        this.module = module;
        return this;
    }
    public String getModule() {
        return this.module;
    }

    public DescribePvtzStatisticsZoneOverviewRequest setNetworkParams(java.util.List<DescribePvtzStatisticsZoneOverviewRequestNetworkParams> networkParams) {
        this.networkParams = networkParams;
        return this;
    }
    public java.util.List<DescribePvtzStatisticsZoneOverviewRequestNetworkParams> getNetworkParams() {
        return this.networkParams;
    }

    public DescribePvtzStatisticsZoneOverviewRequest setOverviewPeriod(String overviewPeriod) {
        this.overviewPeriod = overviewPeriod;
        return this;
    }
    public String getOverviewPeriod() {
        return this.overviewPeriod;
    }

    public DescribePvtzStatisticsZoneOverviewRequest setServerRegion(String serverRegion) {
        this.serverRegion = serverRegion;
        return this;
    }
    public String getServerRegion() {
        return this.serverRegion;
    }

    public static class DescribePvtzStatisticsZoneOverviewRequestNetworkParams extends TeaModel {
        /**
         * <p>The region ID of the VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>VPC ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf68l2l04nqoyg7ie1kaw</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The VPC owner.</p>
         * 
         * <strong>example:</strong>
         * <p>5209821778041881</p>
         */
        @NameInMap("VpcOwner")
        public String vpcOwner;

        /**
         * <p>The VPC type. Valid values:</p>
         * <ul>
         * <li><p>STANDARD: standard VPC.</p>
         * </li>
         * <li><p>EDS: Wuying Workspace VPC.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("VpcType")
        public String vpcType;

        public static DescribePvtzStatisticsZoneOverviewRequestNetworkParams build(java.util.Map<String, ?> map) throws Exception {
            DescribePvtzStatisticsZoneOverviewRequestNetworkParams self = new DescribePvtzStatisticsZoneOverviewRequestNetworkParams();
            return TeaModel.build(map, self);
        }

        public DescribePvtzStatisticsZoneOverviewRequestNetworkParams setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribePvtzStatisticsZoneOverviewRequestNetworkParams setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribePvtzStatisticsZoneOverviewRequestNetworkParams setVpcOwner(String vpcOwner) {
            this.vpcOwner = vpcOwner;
            return this;
        }
        public String getVpcOwner() {
            return this.vpcOwner;
        }

        public DescribePvtzStatisticsZoneOverviewRequestNetworkParams setVpcType(String vpcType) {
            this.vpcType = vpcType;
            return this;
        }
        public String getVpcType() {
            return this.vpcType;
        }

    }

}
