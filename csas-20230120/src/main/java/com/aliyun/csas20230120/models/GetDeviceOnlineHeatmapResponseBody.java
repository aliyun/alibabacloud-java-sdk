// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class GetDeviceOnlineHeatmapResponseBody extends TeaModel {
    /**
     * <p>The minute-level heartbeat details of the user endpoint device, sorted in ascending order by minute timestamp. A maximum of one record is retained per minute for the same device. Some online minutes may only have heatmap ticks without heartbeat details. An empty array is returned if no heartbeat details exist within the query range.</p>
     */
    @NameInMap("DeviceOnlineDetails")
    public java.util.List<GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails> deviceOnlineDetails;

    /**
     * <p>The distribution of online periods.</p>
     */
    @NameInMap("DeviceOnlineHeatmap")
    public java.util.List<java.util.List<Long>> deviceOnlineHeatmap;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D6707286-A50E-57B1-B2CF-EFAC59E850D8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDeviceOnlineHeatmapResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDeviceOnlineHeatmapResponseBody self = new GetDeviceOnlineHeatmapResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDeviceOnlineHeatmapResponseBody setDeviceOnlineDetails(java.util.List<GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails> deviceOnlineDetails) {
        this.deviceOnlineDetails = deviceOnlineDetails;
        return this;
    }
    public java.util.List<GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails> getDeviceOnlineDetails() {
        return this.deviceOnlineDetails;
    }

    public GetDeviceOnlineHeatmapResponseBody setDeviceOnlineHeatmap(java.util.List<java.util.List<Long>> deviceOnlineHeatmap) {
        this.deviceOnlineHeatmap = deviceOnlineHeatmap;
        return this;
    }
    public java.util.List<java.util.List<Long>> getDeviceOnlineHeatmap() {
        return this.deviceOnlineHeatmap;
    }

    public GetDeviceOnlineHeatmapResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails extends TeaModel {
        /**
         * <p>The status of the endpoint client. Valid values:</p>
         * <ul>
         * <li><strong>Online</strong>: The client is online.</li>
         * <li><strong>Offline</strong>: The client is offline.
         * The online tick for the device in the heatmap may still be present when a device heartbeat is received.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Online</p>
         */
        @NameInMap("AppStatus")
        public String appStatus;

        /**
         * <p>The version number of the SASE endpoint client.</p>
         * 
         * <strong>example:</strong>
         * <p>4.8.0</p>
         */
        @NameInMap("AppVersion")
        public String appVersion;

        /**
         * <p>The status of the client auto-login feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect.</li>
         * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("AutoLoginStatus")
        public String autoLoginStatus;

        /**
         * <p>The ID of the user endpoint device associated with the heartbeat for the minute.</p>
         * 
         * <strong>example:</strong>
         * <p>2987b3e0-8108-2f99-4d18-3b4f1c1****</p>
         */
        @NameInMap("DevTag")
        public String devTag;

        /**
         * <p>The operating system type of the user endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>windows</p>
         */
        @NameInMap("DevType")
        public String devType;

        /**
         * <p>The status of the data loss prevention (DLP) feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect.</li>
         * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
         * <li><strong>Unauthorized</strong>: Not authorized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("DlpStatus")
        public String dlpStatus;

        /**
         * <p>The status of the anti-intrusion feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect. This value is also returned when the online status of endpoint protection cannot be obtained.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("EdrStatus")
        public String edrStatus;

        /**
         * <p>The hostname of the user endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>DESKTOP-01</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The status of the Internet access feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect.</li>
         * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("IaStatus")
        public String iaStatus;

        /**
         * <p>The UNIX millisecond timestamp of the start of the minute. Online records are grouped into the query date based on UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>1786239000000</p>
         */
        @NameInMap("MinuteTs")
        public Long minuteTs;

        /**
         * <p>The status of the network access control (NAC) feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect.</li>
         * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("NacStatus")
        public String nacStatus;

        /**
         * <p>The status of the private network access feature. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: In effect.</li>
         * <li><strong>Disabled</strong>: Not in effect.</li>
         * <li><strong>Unprovisioned</strong>: Not provisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("PaStatus")
        public String paStatus;

        /**
         * <p>The ID of the SASE user associated with the heartbeat for the minute.</p>
         * 
         * <strong>example:</strong>
         * <p>su_e8f218fb171edd167c2ad917d21f53148bdefc510ca1f3c3cc0249d3643d****</p>
         */
        @NameInMap("SaseUserId")
        public String saseUserId;

        /**
         * <p>The CPU utilization, represented as a decimal from 0 to 1, with up to four decimal places. For example, 0.1429 indicates 14.29%. No value is available if no valid proportion is collected.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1429</p>
         */
        @NameInMap("UsedCpu")
        public Double usedCpu;

        /**
         * <p>The memory utilization, represented as a decimal from 0 to 1, with up to four decimal places. For example, 0.5313 indicates 53.13%. No value is available if no valid proportion is collected.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5313</p>
         */
        @NameInMap("UsedMemory")
        public Double usedMemory;

        /**
         * <p>The username associated with the heartbeat for the minute.</p>
         * 
         * <strong>example:</strong>
         * <p>Mr. Wang</p>
         */
        @NameInMap("Username")
        public String username;

        public static GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails build(java.util.Map<String, ?> map) throws Exception {
            GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails self = new GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails();
            return TeaModel.build(map, self);
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setAppStatus(String appStatus) {
            this.appStatus = appStatus;
            return this;
        }
        public String getAppStatus() {
            return this.appStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setAppVersion(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }
        public String getAppVersion() {
            return this.appVersion;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setAutoLoginStatus(String autoLoginStatus) {
            this.autoLoginStatus = autoLoginStatus;
            return this;
        }
        public String getAutoLoginStatus() {
            return this.autoLoginStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setDevTag(String devTag) {
            this.devTag = devTag;
            return this;
        }
        public String getDevTag() {
            return this.devTag;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setDevType(String devType) {
            this.devType = devType;
            return this;
        }
        public String getDevType() {
            return this.devType;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setDlpStatus(String dlpStatus) {
            this.dlpStatus = dlpStatus;
            return this;
        }
        public String getDlpStatus() {
            return this.dlpStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setEdrStatus(String edrStatus) {
            this.edrStatus = edrStatus;
            return this;
        }
        public String getEdrStatus() {
            return this.edrStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setIaStatus(String iaStatus) {
            this.iaStatus = iaStatus;
            return this;
        }
        public String getIaStatus() {
            return this.iaStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setMinuteTs(Long minuteTs) {
            this.minuteTs = minuteTs;
            return this;
        }
        public Long getMinuteTs() {
            return this.minuteTs;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setNacStatus(String nacStatus) {
            this.nacStatus = nacStatus;
            return this;
        }
        public String getNacStatus() {
            return this.nacStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setPaStatus(String paStatus) {
            this.paStatus = paStatus;
            return this;
        }
        public String getPaStatus() {
            return this.paStatus;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setSaseUserId(String saseUserId) {
            this.saseUserId = saseUserId;
            return this;
        }
        public String getSaseUserId() {
            return this.saseUserId;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setUsedCpu(Double usedCpu) {
            this.usedCpu = usedCpu;
            return this;
        }
        public Double getUsedCpu() {
            return this.usedCpu;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setUsedMemory(Double usedMemory) {
            this.usedMemory = usedMemory;
            return this;
        }
        public Double getUsedMemory() {
            return this.usedMemory;
        }

        public GetDeviceOnlineHeatmapResponseBodyDeviceOnlineDetails setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

}
