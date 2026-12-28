// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSiteMonitorRequest extends TeaModel {
    /**
     * <p>The target address to monitor. Specify a URL, domain name, or IP address based on the probing protocol of the task.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("address")
    public String address;

    /**
     * <p>The custom probing schedule, which specifies the probing days of the week, start and end hours, and time zone.</p>
     */
    @NameInMap("customSchedule")
    public UpdateSiteMonitorRequestCustomSchedule customSchedule;

    /**
     * <p>The time interval between two consecutive probes. Values from 1 to 60 are interpreted as minutes, and values from 1000 to 60000 are interpreted as milliseconds. Available values in milliseconds are subject to account permissions and probe types.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("interval")
    public Integer interval;

    /**
     * <p>The unit of the probing interval. min indicates minutes, and ms indicates milliseconds. When updating interval, the server determines the actual unit based on its value.</p>
     * 
     * <strong>example:</strong>
     * <p>min</p>
     */
    @NameInMap("intervalUnit")
    public String intervalUnit;

    /**
     * <p>The list of detection points used to perform probes. Each item describes the city, carrier, and network type of a detection point.</p>
     */
    @NameInMap("ispCities")
    public java.util.List<UpdateSiteMonitorRequestIspCities> ispCities;

    /**
     * <p>The extended configuration corresponding to the probing protocol, passed as a JSON string. The supported configuration items vary depending on the probing protocol of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;http_method&quot;:&quot;get&quot;}</p>
     */
    @NameInMap("option")
    public String option;

    /**
     * <p>The updated name of the site monitoring task.</p>
     * 
     * <strong>example:</strong>
     * <p>test_with_api_v2</p>
     */
    @NameInMap("taskName")
    public String taskName;

    public static UpdateSiteMonitorRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSiteMonitorRequest self = new UpdateSiteMonitorRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSiteMonitorRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public UpdateSiteMonitorRequest setCustomSchedule(UpdateSiteMonitorRequestCustomSchedule customSchedule) {
        this.customSchedule = customSchedule;
        return this;
    }
    public UpdateSiteMonitorRequestCustomSchedule getCustomSchedule() {
        return this.customSchedule;
    }

    public UpdateSiteMonitorRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public UpdateSiteMonitorRequest setIntervalUnit(String intervalUnit) {
        this.intervalUnit = intervalUnit;
        return this;
    }
    public String getIntervalUnit() {
        return this.intervalUnit;
    }

    public UpdateSiteMonitorRequest setIspCities(java.util.List<UpdateSiteMonitorRequestIspCities> ispCities) {
        this.ispCities = ispCities;
        return this;
    }
    public java.util.List<UpdateSiteMonitorRequestIspCities> getIspCities() {
        return this.ispCities;
    }

    public UpdateSiteMonitorRequest setOption(String option) {
        this.option = option;
        return this;
    }
    public String getOption() {
        return this.option;
    }

    public UpdateSiteMonitorRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public static class UpdateSiteMonitorRequestCustomSchedule extends TeaModel {
        /**
         * <p>The list of day numbers of the week when probes are executed.</p>
         */
        @NameInMap("days")
        public java.util.List<Integer> days;

        /**
         * <p>The end hour of the probing period, using the time zone specified by timeZone.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("endHour")
        public Integer endHour;

        /**
         * <p>The start hour of the probing period, using the time zone specified by timeZone.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("startHour")
        public Integer startHour;

        /**
         * <p>The time zone of the probing schedule, used to interpret startHour and endHour.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static UpdateSiteMonitorRequestCustomSchedule build(java.util.Map<String, ?> map) throws Exception {
            UpdateSiteMonitorRequestCustomSchedule self = new UpdateSiteMonitorRequestCustomSchedule();
            return TeaModel.build(map, self);
        }

        public UpdateSiteMonitorRequestCustomSchedule setDays(java.util.List<Integer> days) {
            this.days = days;
            return this;
        }
        public java.util.List<Integer> getDays() {
            return this.days;
        }

        public UpdateSiteMonitorRequestCustomSchedule setEndHour(Integer endHour) {
            this.endHour = endHour;
            return this;
        }
        public Integer getEndHour() {
            return this.endHour;
        }

        public UpdateSiteMonitorRequestCustomSchedule setStartHour(Integer startHour) {
            this.startHour = startHour;
            return this;
        }
        public Integer getStartHour() {
            return this.startHour;
        }

        public UpdateSiteMonitorRequestCustomSchedule setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

    public static class UpdateSiteMonitorRequestIspCities extends TeaModel {
        /**
         * <p>The code of the city where the detection point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>571</p>
         */
        @NameInMap("city")
        public String city;

        /**
         * <p>The code of the carrier to which the detection point belongs. isp and city are used together to match detection points.</p>
         * 
         * <strong>example:</strong>
         * <p>464</p>
         */
        @NameInMap("isp")
        public String isp;

        /**
         * <p>The network type of the detection point, such as IDC (data center), LASTMILE (last mile), and MOBILE (mobile network). Available types depend on the detection point and task type.</p>
         * 
         * <strong>example:</strong>
         * <p>IDC</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateSiteMonitorRequestIspCities build(java.util.Map<String, ?> map) throws Exception {
            UpdateSiteMonitorRequestIspCities self = new UpdateSiteMonitorRequestIspCities();
            return TeaModel.build(map, self);
        }

        public UpdateSiteMonitorRequestIspCities setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public UpdateSiteMonitorRequestIspCities setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public UpdateSiteMonitorRequestIspCities setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
