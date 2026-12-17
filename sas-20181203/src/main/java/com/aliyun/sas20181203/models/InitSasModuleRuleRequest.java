// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InitSasModuleRuleRequest extends TeaModel {
    /**
     * <p>Specifies the automatic protection binding mode for new assets. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: No binding.</li>
     * <li><strong>1</strong>: Bind only for free protection.</li>
     * <li><strong>2</strong>: Bind for paid protection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoBind")
    public Integer autoBind;

    /**
     * <p>The list of asset instances.</p>
     */
    @NameInMap("Instances")
    public java.util.List<InitSasModuleRuleRequestInstances> instances;

    /**
     * <p>Specifies whether to activate the service in trial mode. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Trial mode.</li>
     * <li><strong>false</strong>: Official activation.</li>
     * </ul>
     */
    @NameInMap("IsTrial")
    public Boolean isTrial;

    public static InitSasModuleRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        InitSasModuleRuleRequest self = new InitSasModuleRuleRequest();
        return TeaModel.build(map, self);
    }

    public InitSasModuleRuleRequest setAutoBind(Integer autoBind) {
        this.autoBind = autoBind;
        return this;
    }
    public Integer getAutoBind() {
        return this.autoBind;
    }

    public InitSasModuleRuleRequest setInstances(java.util.List<InitSasModuleRuleRequestInstances> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<InitSasModuleRuleRequestInstances> getInstances() {
        return this.instances;
    }

    public InitSasModuleRuleRequest setIsTrial(Boolean isTrial) {
        this.isTrial = isTrial;
        return this;
    }
    public Boolean getIsTrial() {
        return this.isTrial;
    }

    public static class InitSasModuleRuleRequestInstances extends TeaModel {
        /**
         * <p>The number of CPU cores of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Cores")
        public Integer cores;

        /**
         * <p>The ID of the ECS instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18ifsr1tu1dx39****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region ID of the asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The UUID of the asset instance, which is the Server Guard agent UUID.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1587bedb-fdb4-48c4-9330-****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static InitSasModuleRuleRequestInstances build(java.util.Map<String, ?> map) throws Exception {
            InitSasModuleRuleRequestInstances self = new InitSasModuleRuleRequestInstances();
            return TeaModel.build(map, self);
        }

        public InitSasModuleRuleRequestInstances setCores(Integer cores) {
            this.cores = cores;
            return this;
        }
        public Integer getCores() {
            return this.cores;
        }

        public InitSasModuleRuleRequestInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public InitSasModuleRuleRequestInstances setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public InitSasModuleRuleRequestInstances setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
