// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasInstancesResponseBody extends TeaModel {
    /**
     * <p>The list of application protection instances.</p>
     */
    @NameInMap("Instances")
    public java.util.List<DescribeSasInstancesResponseBodyInstances> instances;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>43E763AE-E620-50FC-9859-055886036D1A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of instances that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeSasInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasInstancesResponseBody self = new DescribeSasInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasInstancesResponseBody setInstances(java.util.List<DescribeSasInstancesResponseBodyInstances> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<DescribeSasInstancesResponseBodyInstances> getInstances() {
        return this.instances;
    }

    public DescribeSasInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSasInstancesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSasInstancesResponseBodyInstances extends TeaModel {
        /**
         * <p>The access method of the instance. Valid values:</p>
         * <ul>
         * <li>ATTACH: Automatic access.</li>
         * <li>MANUAL: Manual access.</li>
         * <li>ACK: ACK access.</li>
         * <li>SAE: SAE access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ATTACH</p>
         */
        @NameInMap("AccessMethod")
        public String accessMethod;

        /**
         * <p>The version of the RASP agent.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.1</p>
         */
        @NameInMap("AgentVersion")
        public String agentVersion;

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>67c7bf86301e0b331dda69fb</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        /**
         * <p>The application name.</p>
         * 
         * <strong>example:</strong>
         * <p>Multi-template application verification</p>
         */
        @NameInMap("ApplicationName")
        public String applicationName;

        /**
         * <p>Specifies whether protection circuit breaking is triggered. Valid values:</p>
         * <ul>
         * <li>true: Circuit breaking is triggered.</li>
         * <li>false: Circuit breaking is not triggered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CircuitSwitch")
        public Boolean circuitSwitch;

        /**
         * <p>The host ID.</p>
         * 
         * <strong>example:</strong>
         * <p>100.120.160.154</p>
         */
        @NameInMap("HostId")
        public String hostId;

        /**
         * <p>The hostname of the host where the instance resides.</p>
         * 
         * <strong>example:</strong>
         * <p>myhost</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>113.77.105.73</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The programming language used by the application. Valid values:</p>
         * <ul>
         * <li>java: Java.</li>
         * <li>nodejs: Node.js.</li>
         * <li>php: PHP.</li>
         * <li>python: Python.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>php</p>
         */
        @NameInMap("Language")
        public String language;

        /**
         * <p>The version of the programming language used by the application.</p>
         * 
         * <strong>example:</strong>
         * <p>1.8</p>
         */
        @NameInMap("LanguageVersion")
        public String languageVersion;

        /**
         * <p>The name of the operating system.</p>
         * 
         * <strong>example:</strong>
         * <p>linux</p>
         */
        @NameInMap("OsName")
        public String osName;

        /**
         * <p>The version of the operating system. This value is not returned currently.</p>
         * 
         * <strong>example:</strong>
         * <p>7.9</p>
         */
        @NameInMap("OsVersion")
        public String osVersion;

        /**
         * <p>The process ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("Pid")
        public String pid;

        /**
         * <p>The programming language used by the application. Valid values:</p>
         * <ul>
         * <li>java: Java.</li>
         * <li>nodejs: Node.js.</li>
         * <li>php: PHP.</li>
         * <li>python: Python.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>java</p>
         */
        @NameInMap("RaspType")
        public String raspType;

        /**
         * <p>The authorization status of the instance. Valid values:</p>
         * <ul>
         * <li>0: Authorized.</li>
         * <li>1: Unauthorized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SaleValidity")
        public Integer saleValidity;

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li>online: Online.</li>
         * <li>offline: Offline.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("State")
        public String state;

        public static DescribeSasInstancesResponseBodyInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasInstancesResponseBodyInstances self = new DescribeSasInstancesResponseBodyInstances();
            return TeaModel.build(map, self);
        }

        public DescribeSasInstancesResponseBodyInstances setAccessMethod(String accessMethod) {
            this.accessMethod = accessMethod;
            return this;
        }
        public String getAccessMethod() {
            return this.accessMethod;
        }

        public DescribeSasInstancesResponseBodyInstances setAgentVersion(String agentVersion) {
            this.agentVersion = agentVersion;
            return this;
        }
        public String getAgentVersion() {
            return this.agentVersion;
        }

        public DescribeSasInstancesResponseBodyInstances setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public DescribeSasInstancesResponseBodyInstances setApplicationName(String applicationName) {
            this.applicationName = applicationName;
            return this;
        }
        public String getApplicationName() {
            return this.applicationName;
        }

        public DescribeSasInstancesResponseBodyInstances setCircuitSwitch(Boolean circuitSwitch) {
            this.circuitSwitch = circuitSwitch;
            return this;
        }
        public Boolean getCircuitSwitch() {
            return this.circuitSwitch;
        }

        public DescribeSasInstancesResponseBodyInstances setHostId(String hostId) {
            this.hostId = hostId;
            return this;
        }
        public String getHostId() {
            return this.hostId;
        }

        public DescribeSasInstancesResponseBodyInstances setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public DescribeSasInstancesResponseBodyInstances setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeSasInstancesResponseBodyInstances setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public DescribeSasInstancesResponseBodyInstances setLanguageVersion(String languageVersion) {
            this.languageVersion = languageVersion;
            return this;
        }
        public String getLanguageVersion() {
            return this.languageVersion;
        }

        public DescribeSasInstancesResponseBodyInstances setOsName(String osName) {
            this.osName = osName;
            return this;
        }
        public String getOsName() {
            return this.osName;
        }

        public DescribeSasInstancesResponseBodyInstances setOsVersion(String osVersion) {
            this.osVersion = osVersion;
            return this;
        }
        public String getOsVersion() {
            return this.osVersion;
        }

        public DescribeSasInstancesResponseBodyInstances setPid(String pid) {
            this.pid = pid;
            return this;
        }
        public String getPid() {
            return this.pid;
        }

        public DescribeSasInstancesResponseBodyInstances setRaspType(String raspType) {
            this.raspType = raspType;
            return this;
        }
        public String getRaspType() {
            return this.raspType;
        }

        public DescribeSasInstancesResponseBodyInstances setSaleValidity(Integer saleValidity) {
            this.saleValidity = saleValidity;
            return this;
        }
        public Integer getSaleValidity() {
            return this.saleValidity;
        }

        public DescribeSasInstancesResponseBodyInstances setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
