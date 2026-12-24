// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the API request, which can be used to locate the call.</p>
     * 
     * <strong>example:</strong>
     * <p>69AA0000-0012-4ED1-8100-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The details of the site monitoring task, including the probing configuration, scheduling settings, and task status.</p>
     */
    @NameInMap("siteMonitor")
    public GetSiteMonitorResponseBodySiteMonitor siteMonitor;

    public static GetSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSiteMonitorResponseBody self = new GetSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSiteMonitorResponseBody setSiteMonitor(GetSiteMonitorResponseBodySiteMonitor siteMonitor) {
        this.siteMonitor = siteMonitor;
        return this;
    }
    public GetSiteMonitorResponseBodySiteMonitor getSiteMonitor() {
        return this.siteMonitor;
    }

    public static class GetSiteMonitorResponseBodySiteMonitorCustomSchedule extends TeaModel {
        /**
         * <p>The list of day numbers of the week when probing is executed.</p>
         */
        @NameInMap("days")
        public java.util.List<Integer> days;

        /**
         * <p>The end hour of the daily probing period, interpreted in the time zone specified by <code>timeZone</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("endHour")
        public Integer endHour;

        /**
         * <p>The start hour of the daily probing period, interpreted in the time zone specified by <code>timeZone</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("startHour")
        public Integer startHour;

        /**
         * <p>The time zone used for the daily probing period.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static GetSiteMonitorResponseBodySiteMonitorCustomSchedule build(java.util.Map<String, ?> map) throws Exception {
            GetSiteMonitorResponseBodySiteMonitorCustomSchedule self = new GetSiteMonitorResponseBodySiteMonitorCustomSchedule();
            return TeaModel.build(map, self);
        }

        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule setDays(java.util.List<Integer> days) {
            this.days = days;
            return this;
        }
        public java.util.List<Integer> getDays() {
            return this.days;
        }

        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule setEndHour(Integer endHour) {
            this.endHour = endHour;
            return this;
        }
        public Integer getEndHour() {
            return this.endHour;
        }

        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule setStartHour(Integer startHour) {
            this.startHour = startHour;
            return this;
        }
        public Integer getStartHour() {
            return this.startHour;
        }

        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

    public static class GetSiteMonitorResponseBodySiteMonitorIspCities extends TeaModel {
        /**
         * <p>The code of the city where the detection point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>546</p>
         */
        @NameInMap("city")
        public String city;

        /**
         * <p>The name of the city where the detection point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        @NameInMap("cityName")
        public String cityName;

        /**
         * <p>The code of the carrier to which the detection point belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>465</p>
         */
        @NameInMap("isp")
        public String isp;

        /**
         * <p>The name of the carrier to which the detection point belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba</p>
         */
        @NameInMap("ispName")
        public String ispName;

        /**
         * <p>The node type of the detection point. For example, <code>IDC</code> indicates a data center detection node.</p>
         * 
         * <strong>example:</strong>
         * <p>IDC</p>
         */
        @NameInMap("type")
        public String type;

        public static GetSiteMonitorResponseBodySiteMonitorIspCities build(java.util.Map<String, ?> map) throws Exception {
            GetSiteMonitorResponseBodySiteMonitorIspCities self = new GetSiteMonitorResponseBodySiteMonitorIspCities();
            return TeaModel.build(map, self);
        }

        public GetSiteMonitorResponseBodySiteMonitorIspCities setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public GetSiteMonitorResponseBodySiteMonitorIspCities setCityName(String cityName) {
            this.cityName = cityName;
            return this;
        }
        public String getCityName() {
            return this.cityName;
        }

        public GetSiteMonitorResponseBodySiteMonitorIspCities setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public GetSiteMonitorResponseBodySiteMonitorIspCities setIspName(String ispName) {
            this.ispName = ispName;
            return this;
        }
        public String getIspName() {
            return this.ispName;
        }

        public GetSiteMonitorResponseBodySiteMonitorIspCities setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSiteMonitorResponseBodySiteMonitorTags extends TeaModel {
        /**
         * <p>The key of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>a</p>
         */
        @NameInMap("value")
        public String value;

        public static GetSiteMonitorResponseBodySiteMonitorTags build(java.util.Map<String, ?> map) throws Exception {
            GetSiteMonitorResponseBodySiteMonitorTags self = new GetSiteMonitorResponseBodySiteMonitorTags();
            return TeaModel.build(map, self);
        }

        public GetSiteMonitorResponseBodySiteMonitorTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetSiteMonitorResponseBodySiteMonitorTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetSiteMonitorResponseBodySiteMonitorVpcConfig extends TeaModel {
        /**
         * <p>The region ID of the VPC used for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The ID of the security group used in the internal network probing configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1000000000000000001</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The ID of the VPC used for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1000000000000000002</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <p>The ID of the vSwitch used for internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1000000000000000003</p>
         */
        @NameInMap("vswitchId")
        public String vswitchId;

        public static GetSiteMonitorResponseBodySiteMonitorVpcConfig build(java.util.Map<String, ?> map) throws Exception {
            GetSiteMonitorResponseBodySiteMonitorVpcConfig self = new GetSiteMonitorResponseBodySiteMonitorVpcConfig();
            return TeaModel.build(map, self);
        }

        public GetSiteMonitorResponseBodySiteMonitorVpcConfig setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetSiteMonitorResponseBodySiteMonitorVpcConfig setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetSiteMonitorResponseBodySiteMonitorVpcConfig setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public GetSiteMonitorResponseBodySiteMonitorVpcConfig setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

    }

    public static class GetSiteMonitorResponseBodySiteMonitor extends TeaModel {
        /**
         * <p>The target address for task probing. HTTP(S) probing uses a URL, and PING probing uses a domain name or an IP address.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
         */
        @NameInMap("address")
        public String address;

        /**
         * <p>The type of detection points used by the task. For example, <code>PC</code> indicates PC-based detection.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("agentGroup")
        public String agentGroup;

        /**
         * <p>The scheduling configuration for executing probing on specified days of the week and daily time periods.</p>
         */
        @NameInMap("customSchedule")
        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule customSchedule;

        /**
         * <p>The probing interval value configured for the task. The <code>intervalUnit</code> parameter returns the unit marker.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("interval")
        public Integer interval;

        /**
         * <p>The unit marker of the probing interval returned by the API operation. <code>min</code> indicates minutes, and <code>ms</code> indicates milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>min</p>
         */
        @NameInMap("intervalUnit")
        public String intervalUnit;

        /**
         * <p>The list of detection points used by the task, including the city, carrier, and node type of each detection point.</p>
         */
        @NameInMap("ispCities")
        public java.util.List<GetSiteMonitorResponseBodySiteMonitorIspCities> ispCities;

        /**
         * <p>The extended probing configuration of the task, returned as a JSON string. The configuration items vary depending on the task type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;diagnosis_ping&quot;:false,&quot;failure_rate&quot;:0.5,&quot;ping_num&quot;:13,&quot;diagnosis_mtr&quot;:false,&quot;hops&quot;:30,&quot;traceroute&quot;:0}</p>
         */
        @NameInMap("option")
        public String option;

        /**
         * <p>The region of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acf000000000001</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The resource tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<GetSiteMonitorResponseBodySiteMonitorTags> tags;

        /**
         * <p>The returned ID of the site monitoring task, which corresponds to the <code>taskId</code> in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>3a64aa01-02bc-4e6d-8f00-0123456789ab</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The name of the site monitoring task.</p>
         * 
         * <strong>example:</strong>
         * <p>test_customScheduleTask</p>
         */
        @NameInMap("taskName")
        public String taskName;

        /**
         * <p>The status code of the site monitoring task. For example, <code>1</code> indicates that the task is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("taskState")
        public Integer taskState;

        /**
         * <p>The probing type of the site monitoring task. For example, <code>PING</code> indicates Ping probing.</p>
         * 
         * <strong>example:</strong>
         * <p>PING</p>
         */
        @NameInMap("taskType")
        public String taskType;

        /**
         * <p>The internal network probing configuration in a VPC, including the VPC, vSwitch, security group, and region.</p>
         */
        @NameInMap("vpcConfig")
        public GetSiteMonitorResponseBodySiteMonitorVpcConfig vpcConfig;

        public static GetSiteMonitorResponseBodySiteMonitor build(java.util.Map<String, ?> map) throws Exception {
            GetSiteMonitorResponseBodySiteMonitor self = new GetSiteMonitorResponseBodySiteMonitor();
            return TeaModel.build(map, self);
        }

        public GetSiteMonitorResponseBodySiteMonitor setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public GetSiteMonitorResponseBodySiteMonitor setAgentGroup(String agentGroup) {
            this.agentGroup = agentGroup;
            return this;
        }
        public String getAgentGroup() {
            return this.agentGroup;
        }

        public GetSiteMonitorResponseBodySiteMonitor setCustomSchedule(GetSiteMonitorResponseBodySiteMonitorCustomSchedule customSchedule) {
            this.customSchedule = customSchedule;
            return this;
        }
        public GetSiteMonitorResponseBodySiteMonitorCustomSchedule getCustomSchedule() {
            return this.customSchedule;
        }

        public GetSiteMonitorResponseBodySiteMonitor setInterval(Integer interval) {
            this.interval = interval;
            return this;
        }
        public Integer getInterval() {
            return this.interval;
        }

        public GetSiteMonitorResponseBodySiteMonitor setIntervalUnit(String intervalUnit) {
            this.intervalUnit = intervalUnit;
            return this;
        }
        public String getIntervalUnit() {
            return this.intervalUnit;
        }

        public GetSiteMonitorResponseBodySiteMonitor setIspCities(java.util.List<GetSiteMonitorResponseBodySiteMonitorIspCities> ispCities) {
            this.ispCities = ispCities;
            return this;
        }
        public java.util.List<GetSiteMonitorResponseBodySiteMonitorIspCities> getIspCities() {
            return this.ispCities;
        }

        public GetSiteMonitorResponseBodySiteMonitor setOption(String option) {
            this.option = option;
            return this;
        }
        public String getOption() {
            return this.option;
        }

        public GetSiteMonitorResponseBodySiteMonitor setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetSiteMonitorResponseBodySiteMonitor setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetSiteMonitorResponseBodySiteMonitor setTags(java.util.List<GetSiteMonitorResponseBodySiteMonitorTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<GetSiteMonitorResponseBodySiteMonitorTags> getTags() {
            return this.tags;
        }

        public GetSiteMonitorResponseBodySiteMonitor setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetSiteMonitorResponseBodySiteMonitor setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public GetSiteMonitorResponseBodySiteMonitor setTaskState(Integer taskState) {
            this.taskState = taskState;
            return this;
        }
        public Integer getTaskState() {
            return this.taskState;
        }

        public GetSiteMonitorResponseBodySiteMonitor setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

        public GetSiteMonitorResponseBodySiteMonitor setVpcConfig(GetSiteMonitorResponseBodySiteMonitorVpcConfig vpcConfig) {
            this.vpcConfig = vpcConfig;
            return this;
        }
        public GetSiteMonitorResponseBodySiteMonitorVpcConfig getVpcConfig() {
            return this.vpcConfig;
        }

    }

}
