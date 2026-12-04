// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatelliteMachinesResponseBody extends TeaModel {
    /**
     * <p>The list of machines bound to the environment agent. Currently, an environment agent can be bound to at most one machine.</p>
     */
    @NameInMap("machines")
    public java.util.List<ListSatelliteMachinesResponseBodyMachines> machines;

    /**
     * <p>The maximum number of entries per page used for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. An empty string indicates that no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of bound machines.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListSatelliteMachinesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSatelliteMachinesResponseBody self = new ListSatelliteMachinesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSatelliteMachinesResponseBody setMachines(java.util.List<ListSatelliteMachinesResponseBodyMachines> machines) {
        this.machines = machines;
        return this;
    }
    public java.util.List<ListSatelliteMachinesResponseBodyMachines> getMachines() {
        return this.machines;
    }

    public ListSatelliteMachinesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSatelliteMachinesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSatelliteMachinesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSatelliteMachinesResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListSatelliteMachinesResponseBodyMachines extends TeaModel {
        /**
         * <p>The time when the machine was bound to the environment agent. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("boundAt")
        public String boundAt;

        /**
         * <p>The list of capabilities reported by the machine. This is an empty array if no capabilities are reported.</p>
         */
        @NameInMap("capabilities")
        public java.util.List<java.util.Map<String, ?>> capabilities;

        /**
         * <p>The time when the machine was last online. The time is in ISO 8601 format (UTC) and accurate to seconds. This is an empty string if the machine has never reported status.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:05:00Z</p>
         */
        @NameInMap("lastSeenTime")
        public String lastSeenTime;

        /**
         * <p>The machine ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-0123456789abcdef</p>
         */
        @NameInMap("machineId")
        public String machineId;

        /**
         * <p>The basic information reported by the machine, such as the hostname, IP address, and operating system. This is an empty object if the machine has not reported any information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;hostname&quot;:&quot;prod-host-01&quot;,&quot;os&quot;:&quot;linux&quot;,&quot;arch&quot;:&quot;amd64&quot;}</p>
         */
        @NameInMap("machineInfo")
        public java.util.Map<String, String> machineInfo;

        /**
         * <p>The reason why the machine is offline. Valid values: NEVER_REPORTED (the machine has never reported status), DISCONNECTED (the connection is disconnected), and HEARTBEAT_TIMEOUT (the heartbeat timed out). This is an empty string when the machine is online.</p>
         * 
         * <strong>example:</strong>
         * <p>HEARTBEAT_TIMEOUT</p>
         */
        @NameInMap("offlineReason")
        public String offlineReason;

        /**
         * <p>Indicates whether the machine is currently online.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("online")
        public Boolean online;

        public static ListSatelliteMachinesResponseBodyMachines build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteMachinesResponseBodyMachines self = new ListSatelliteMachinesResponseBodyMachines();
            return TeaModel.build(map, self);
        }

        public ListSatelliteMachinesResponseBodyMachines setBoundAt(String boundAt) {
            this.boundAt = boundAt;
            return this;
        }
        public String getBoundAt() {
            return this.boundAt;
        }

        public ListSatelliteMachinesResponseBodyMachines setCapabilities(java.util.List<java.util.Map<String, ?>> capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getCapabilities() {
            return this.capabilities;
        }

        public ListSatelliteMachinesResponseBodyMachines setLastSeenTime(String lastSeenTime) {
            this.lastSeenTime = lastSeenTime;
            return this;
        }
        public String getLastSeenTime() {
            return this.lastSeenTime;
        }

        public ListSatelliteMachinesResponseBodyMachines setMachineId(String machineId) {
            this.machineId = machineId;
            return this;
        }
        public String getMachineId() {
            return this.machineId;
        }

        public ListSatelliteMachinesResponseBodyMachines setMachineInfo(java.util.Map<String, String> machineInfo) {
            this.machineInfo = machineInfo;
            return this;
        }
        public java.util.Map<String, String> getMachineInfo() {
            return this.machineInfo;
        }

        public ListSatelliteMachinesResponseBodyMachines setOfflineReason(String offlineReason) {
            this.offlineReason = offlineReason;
            return this;
        }
        public String getOfflineReason() {
            return this.offlineReason;
        }

        public ListSatelliteMachinesResponseBodyMachines setOnline(Boolean online) {
            this.online = online;
            return this;
        }
        public Boolean getOnline() {
            return this.online;
        }

    }

}
