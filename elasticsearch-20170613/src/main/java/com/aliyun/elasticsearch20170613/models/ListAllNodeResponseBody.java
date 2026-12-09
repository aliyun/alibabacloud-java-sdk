// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class ListAllNodeResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0D71B597-F3FF-5B56-88D7-74F9D3F7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     */
    @NameInMap("Result")
    public java.util.List<ListAllNodeResponseBodyResult> result;

    public static ListAllNodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAllNodeResponseBody self = new ListAllNodeResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAllNodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAllNodeResponseBody setResult(java.util.List<ListAllNodeResponseBodyResult> result) {
        this.result = result;
        return this;
    }
    public java.util.List<ListAllNodeResponseBodyResult> getResult() {
        return this.result;
    }

    public static class ListAllNodeResponseBodyResult extends TeaModel {
        /**
         * <p>The CPU usage.</p>
         * <blockquote>
         * <p>If <strong>extended</strong> is set to <strong>true</strong> and the monitoring information of the node is being synchronized, this parameter returns null. In this case, wait for 10 seconds and resend the request to obtain the value.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>4.2%</p>
         */
        @NameInMap("cpuPercent")
        public String cpuPercent;

        /**
         * <p>The disk usage.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0%</p>
         */
        @NameInMap("diskUsedPercent")
        public String diskUsedPercent;

        /**
         * <p>The health status of the node. Valid values: GREEN, YELLOW, RED, and GRAY.</p>
         * 
         * <strong>example:</strong>
         * <p>GREEN</p>
         */
        @NameInMap("health")
        public String health;

        /**
         * <p>The JVM memory usage.</p>
         * 
         * <strong>example:</strong>
         * <p>21.6%</p>
         */
        @NameInMap("heapPercent")
        public String heapPercent;

        /**
         * <p>The IP address of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>10.15.XX.XX</p>
         */
        @NameInMap("host")
        public String host;

        /**
         * <p>The 1-minute load.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12</p>
         */
        @NameInMap("loadOneM")
        public String loadOneM;

        /**
         * <p>The node type. Valid values:</p>
         * <ul>
         * <li>MASTER: dedicated master node</li>
         * <li>WORKER: hot node</li>
         * <li>WORKER_WARM: warm node</li>
         * <li>COORDINATING: client node</li>
         * <li>KIBANA: Kibana node</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>WORKER</p>
         */
        @NameInMap("nodeType")
        public String nodeType;

        /**
         * <p>The access port of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>9200</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The node spread state. Valid values: spread (the node is spread), notSpread (the node is not spread), and notInvolved (spreading is not supported). This parameter is not returned when no data is available. The absence of this parameter does not indicate that spreading is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>spread</p>
         */
        @NameInMap("spreadState")
        public String spreadState;

        /**
         * <p>The zone where the node is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static ListAllNodeResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            ListAllNodeResponseBodyResult self = new ListAllNodeResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public ListAllNodeResponseBodyResult setCpuPercent(String cpuPercent) {
            this.cpuPercent = cpuPercent;
            return this;
        }
        public String getCpuPercent() {
            return this.cpuPercent;
        }

        public ListAllNodeResponseBodyResult setDiskUsedPercent(String diskUsedPercent) {
            this.diskUsedPercent = diskUsedPercent;
            return this;
        }
        public String getDiskUsedPercent() {
            return this.diskUsedPercent;
        }

        public ListAllNodeResponseBodyResult setHealth(String health) {
            this.health = health;
            return this;
        }
        public String getHealth() {
            return this.health;
        }

        public ListAllNodeResponseBodyResult setHeapPercent(String heapPercent) {
            this.heapPercent = heapPercent;
            return this;
        }
        public String getHeapPercent() {
            return this.heapPercent;
        }

        public ListAllNodeResponseBodyResult setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public ListAllNodeResponseBodyResult setLoadOneM(String loadOneM) {
            this.loadOneM = loadOneM;
            return this;
        }
        public String getLoadOneM() {
            return this.loadOneM;
        }

        public ListAllNodeResponseBodyResult setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public ListAllNodeResponseBodyResult setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public ListAllNodeResponseBodyResult setSpreadState(String spreadState) {
            this.spreadState = spreadState;
            return this;
        }
        public String getSpreadState() {
            return this.spreadState;
        }

        public ListAllNodeResponseBodyResult setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
