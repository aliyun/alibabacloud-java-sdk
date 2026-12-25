// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateSiteMonitorRequest extends TeaModel {
    /**
     * <p>The address of the monitored object. For HTTP probing, you can specify an HTTP or HTTPS URL.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com">http://www.aliyun.com</a></p>
     */
    @NameInMap("address")
    public String address;

    /**
     * <p>The detection point group used by the probing task. For example, <code>PC</code> indicates the PC client, and <code>FC</code> indicates VPC internal network probing.</p>
     * 
     * <strong>example:</strong>
     * <p>PC</p>
     */
    @NameInMap("agentGroup")
    public String agentGroup;

    /**
     * <p>The custom probing period. You can set when to execute probing by day of the week, start and end hours, and time zone.</p>
     */
    @NameInMap("customSchedule")
    public CreateSiteMonitorRequestCustomSchedule customSchedule;

    /**
     * <p>The polling interval. For scheduled probing, the unit is determined by the server based on the value. For example, <code>1</code> indicates probing once per minute. For one-time public network probing, you can set this parameter to <code>0</code>. For VPC internal network probing, the interval must be a non-zero value.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("interval")
    public Integer interval;

    /**
     * <p>The unit of the polling interval. <code>min</code> indicates minutes, and <code>ms</code> indicates milliseconds. For scheduled probing, the actual unit is determined by the server based on the value of <code>interval</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>min</p>
     */
    @NameInMap("intervalUnit")
    public String intervalUnit;

    /**
     * <p>The list of detection points used for probing. Each detection point can be specified by city, carrier, and network type.</p>
     */
    @NameInMap("ispCities")
    public java.util.List<CreateSiteMonitorRequestIspCities> ispCities;

    /**
     * <p>The advanced options corresponding to the probe type. Pass a JSON object string. The options vary depending on <code>taskType</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;http_method&quot;:&quot;get&quot;}</p>
     */
    @NameInMap("option")
    public String option;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2y7k4m6n8zq</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The resource tags.</p>
     */
    @NameInMap("tags")
    public java.util.List<CreateSiteMonitorRequestTags> tags;

    /**
     * <p>The labels of the site monitoring task. Pass a JSON object string consisting of string keys and values. When specifying a workspace, you must provide both <code>workspace</code> and <code>workspace_region</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;service&quot;:&quot;website&quot;}</p>
     */
    @NameInMap("taskLabels")
    public String taskLabels;

    /**
     * <p>The name of the site monitoring task to be created.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>homepage_probe</p>
     */
    @NameInMap("taskName")
    public String taskName;

    /**
     * <p>The type of probe to execute, such as <code>HTTP</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTP</p>
     */
    @NameInMap("taskType")
    public String taskType;

    /**
     * <p>The network configuration used for VPC internal network probing. When performing internal network probing, you must provide the region, VPC, vSwitch, and security group at the same time.</p>
     */
    @NameInMap("vpcConfig")
    public CreateSiteMonitorRequestVpcConfig vpcConfig;

    public static CreateSiteMonitorRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSiteMonitorRequest self = new CreateSiteMonitorRequest();
        return TeaModel.build(map, self);
    }

    public CreateSiteMonitorRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public CreateSiteMonitorRequest setAgentGroup(String agentGroup) {
        this.agentGroup = agentGroup;
        return this;
    }
    public String getAgentGroup() {
        return this.agentGroup;
    }

    public CreateSiteMonitorRequest setCustomSchedule(CreateSiteMonitorRequestCustomSchedule customSchedule) {
        this.customSchedule = customSchedule;
        return this;
    }
    public CreateSiteMonitorRequestCustomSchedule getCustomSchedule() {
        return this.customSchedule;
    }

    public CreateSiteMonitorRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public CreateSiteMonitorRequest setIntervalUnit(String intervalUnit) {
        this.intervalUnit = intervalUnit;
        return this;
    }
    public String getIntervalUnit() {
        return this.intervalUnit;
    }

    public CreateSiteMonitorRequest setIspCities(java.util.List<CreateSiteMonitorRequestIspCities> ispCities) {
        this.ispCities = ispCities;
        return this;
    }
    public java.util.List<CreateSiteMonitorRequestIspCities> getIspCities() {
        return this.ispCities;
    }

    public CreateSiteMonitorRequest setOption(String option) {
        this.option = option;
        return this;
    }
    public String getOption() {
        return this.option;
    }

    public CreateSiteMonitorRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateSiteMonitorRequest setTags(java.util.List<CreateSiteMonitorRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<CreateSiteMonitorRequestTags> getTags() {
        return this.tags;
    }

    public CreateSiteMonitorRequest setTaskLabels(String taskLabels) {
        this.taskLabels = taskLabels;
        return this;
    }
    public String getTaskLabels() {
        return this.taskLabels;
    }

    public CreateSiteMonitorRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public CreateSiteMonitorRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

    public CreateSiteMonitorRequest setVpcConfig(CreateSiteMonitorRequestVpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }
    public CreateSiteMonitorRequestVpcConfig getVpcConfig() {
        return this.vpcConfig;
    }

    public static class CreateSiteMonitorRequestCustomSchedule extends TeaModel {
        /**
         * <p>The list of days of the week when probing is executed. Specify the days by using day-of-week codes.</p>
         */
        @NameInMap("days")
        public java.util.List<Integer> days;

        /**
         * <p>The end time of the custom probing period, in hours.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("endHour")
        public Integer endHour;

        /**
         * <p>The start time of the custom probing period, in hours.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("startHour")
        public Integer startHour;

        /**
         * <p>The time zone used for the custom probing period.</p>
         * 
         * <strong>example:</strong>
         * <p>Local</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static CreateSiteMonitorRequestCustomSchedule build(java.util.Map<String, ?> map) throws Exception {
            CreateSiteMonitorRequestCustomSchedule self = new CreateSiteMonitorRequestCustomSchedule();
            return TeaModel.build(map, self);
        }

        public CreateSiteMonitorRequestCustomSchedule setDays(java.util.List<Integer> days) {
            this.days = days;
            return this;
        }
        public java.util.List<Integer> getDays() {
            return this.days;
        }

        public CreateSiteMonitorRequestCustomSchedule setEndHour(Integer endHour) {
            this.endHour = endHour;
            return this;
        }
        public Integer getEndHour() {
            return this.endHour;
        }

        public CreateSiteMonitorRequestCustomSchedule setStartHour(Integer startHour) {
            this.startHour = startHour;
            return this;
        }
        public Integer getStartHour() {
            return this.startHour;
        }

        public CreateSiteMonitorRequestCustomSchedule setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

    public static class CreateSiteMonitorRequestIspCities extends TeaModel {
        /**
         * <p>The code of the city where the detection point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>379</p>
         */
        @NameInMap("city")
        public String city;

        /**
         * <p>The code of the carrier to which the detection point belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("isp")
        public String isp;

        /**
         * <p>The network type of the detection point.</p>
         * 
         * <strong>example:</strong>
         * <p>LASTMILE</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateSiteMonitorRequestIspCities build(java.util.Map<String, ?> map) throws Exception {
            CreateSiteMonitorRequestIspCities self = new CreateSiteMonitorRequestIspCities();
            return TeaModel.build(map, self);
        }

        public CreateSiteMonitorRequestIspCities setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public CreateSiteMonitorRequestIspCities setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public CreateSiteMonitorRequestIspCities setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateSiteMonitorRequestTags extends TeaModel {
        /**
         * <p>The key of the cloud resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value corresponding to the cloud resource tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>observability</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateSiteMonitorRequestTags build(java.util.Map<String, ?> map) throws Exception {
            CreateSiteMonitorRequestTags self = new CreateSiteMonitorRequestTags();
            return TeaModel.build(map, self);
        }

        public CreateSiteMonitorRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateSiteMonitorRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateSiteMonitorRequestVpcConfig extends TeaModel {
        /**
         * <p>The ID of the Alibaba Cloud region where the VPC resources used for internal network probing are located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The ID of the security group used when connecting to the VPC for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-2ze9r5p8k3m7x4n6q2da</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The ID of the virtual private cloud (VPC) used for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-2ze7m3q9k4n6r8x2p5da</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <p>The ID of the vSwitch used when connecting to the VPC for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-2ze8q4n7k2m9p5x6r3ca</p>
         */
        @NameInMap("vswitchId")
        public String vswitchId;

        public static CreateSiteMonitorRequestVpcConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateSiteMonitorRequestVpcConfig self = new CreateSiteMonitorRequestVpcConfig();
            return TeaModel.build(map, self);
        }

        public CreateSiteMonitorRequestVpcConfig setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateSiteMonitorRequestVpcConfig setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateSiteMonitorRequestVpcConfig setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public CreateSiteMonitorRequestVpcConfig setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

    }

}
