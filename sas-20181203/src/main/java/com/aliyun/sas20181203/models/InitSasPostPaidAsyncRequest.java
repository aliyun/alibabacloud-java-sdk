// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InitSasPostPaidAsyncRequest extends TeaModel {
    /**
     * <p>The method for automatically binding protection to new assets. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Do not bind.</li>
     * <li><strong>1</strong>: Bind only for the free edition.</li>
     * <li><strong>2</strong>: Bind for both free and paid editions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoBind")
    public Integer autoBind;

    /**
     * <p>Specifies whether to automatically disable the service when the trial plan expires. A value of 1 indicates that the feature is enabled. A value of 0 indicates that the feature is disabled. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoCloseSwitch")
    public Integer autoCloseSwitch;

    /**
     * <p>The list of asset instances.</p>
     */
    @NameInMap("Instances")
    public java.util.List<InitSasPostPaidAsyncRequestInstances> instances;

    /**
     * <p>Specifies whether to activate the service as a trial. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Trial.</li>
     * <li><strong>false</strong>: Official activation.</li>
     * </ul>
     */
    @NameInMap("IsTrial")
    public Boolean isTrial;

    public static InitSasPostPaidAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        InitSasPostPaidAsyncRequest self = new InitSasPostPaidAsyncRequest();
        return TeaModel.build(map, self);
    }

    public InitSasPostPaidAsyncRequest setAutoBind(Integer autoBind) {
        this.autoBind = autoBind;
        return this;
    }
    public Integer getAutoBind() {
        return this.autoBind;
    }

    public InitSasPostPaidAsyncRequest setAutoCloseSwitch(Integer autoCloseSwitch) {
        this.autoCloseSwitch = autoCloseSwitch;
        return this;
    }
    public Integer getAutoCloseSwitch() {
        return this.autoCloseSwitch;
    }

    public InitSasPostPaidAsyncRequest setInstances(java.util.List<InitSasPostPaidAsyncRequestInstances> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<InitSasPostPaidAsyncRequestInstances> getInstances() {
        return this.instances;
    }

    public InitSasPostPaidAsyncRequest setIsTrial(Boolean isTrial) {
        this.isTrial = isTrial;
        return this;
    }
    public Boolean getIsTrial() {
        return this.isTrial;
    }

    public static class InitSasPostPaidAsyncRequestInstances extends TeaModel {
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
         * <p>The UUID of the asset instance, which is the UUID of the Server Guard agent.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1587bedb-fdb4-48c4-9330-****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static InitSasPostPaidAsyncRequestInstances build(java.util.Map<String, ?> map) throws Exception {
            InitSasPostPaidAsyncRequestInstances self = new InitSasPostPaidAsyncRequestInstances();
            return TeaModel.build(map, self);
        }

        public InitSasPostPaidAsyncRequestInstances setCores(Integer cores) {
            this.cores = cores;
            return this;
        }
        public Integer getCores() {
            return this.cores;
        }

        public InitSasPostPaidAsyncRequestInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public InitSasPostPaidAsyncRequestInstances setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public InitSasPostPaidAsyncRequestInstances setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
