// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class QueryConfigResponseBody extends TeaModel {
    /**
     * <p>The result code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The data overview.</p>
     */
    @NameInMap("Data")
    public QueryConfigResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Request processed successfully</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8BD1E58D-0755-42AC-A599-E6B55112EC53</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The request result. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryConfigResponseBody self = new QueryConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryConfigResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public QueryConfigResponseBody setData(QueryConfigResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryConfigResponseBodyData getData() {
        return this.data;
    }

    public QueryConfigResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public QueryConfigResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryConfigResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryConfigResponseBodyDataNacosRunningEnvFencePolicy extends TeaModel {
        /**
         * <p>The list of modules for which security protection is enabled.</p>
         */
        @NameInMap("enabledModules")
        public java.util.List<String> enabledModules;

        /**
         * <p>The interception policy mapping for security protection.</p>
         */
        @NameInMap("interceptPolicy")
        public java.util.Map<String, String> interceptPolicy;

        /**
         * <p>The service name for security protection.</p>
         * 
         * <strong>example:</strong>
         * <p>query_security_check</p>
         */
        @NameInMap("serviceName")
        public String serviceName;

        public static QueryConfigResponseBodyDataNacosRunningEnvFencePolicy build(java.util.Map<String, ?> map) throws Exception {
            QueryConfigResponseBodyDataNacosRunningEnvFencePolicy self = new QueryConfigResponseBodyDataNacosRunningEnvFencePolicy();
            return TeaModel.build(map, self);
        }

        public QueryConfigResponseBodyDataNacosRunningEnvFencePolicy setEnabledModules(java.util.List<String> enabledModules) {
            this.enabledModules = enabledModules;
            return this;
        }
        public java.util.List<String> getEnabledModules() {
            return this.enabledModules;
        }

        public QueryConfigResponseBodyDataNacosRunningEnvFencePolicy setInterceptPolicy(java.util.Map<String, String> interceptPolicy) {
            this.interceptPolicy = interceptPolicy;
            return this;
        }
        public java.util.Map<String, String> getInterceptPolicy() {
            return this.interceptPolicy;
        }

        public QueryConfigResponseBodyDataNacosRunningEnvFencePolicy setServiceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }
        public String getServiceName() {
            return this.serviceName;
        }

    }

    public static class QueryConfigResponseBodyDataNacosRunningEnv extends TeaModel {
        /**
         * <p>Specifies whether empty push protection is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("emptyProtect")
        public Boolean emptyProtect;

        /**
         * <p>Specifies whether Nacos security protection is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("fenceEnabled")
        public Boolean fenceEnabled;

        /**
         * <p>The Nacos security protection policy.</p>
         */
        @NameInMap("fencePolicy")
        public QueryConfigResponseBodyDataNacosRunningEnvFencePolicy fencePolicy;

        /**
         * <p>Specifies whether Nacos canary authentication is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("grayAuth")
        public String grayAuth;

        public static QueryConfigResponseBodyDataNacosRunningEnv build(java.util.Map<String, ?> map) throws Exception {
            QueryConfigResponseBodyDataNacosRunningEnv self = new QueryConfigResponseBodyDataNacosRunningEnv();
            return TeaModel.build(map, self);
        }

        public QueryConfigResponseBodyDataNacosRunningEnv setEmptyProtect(Boolean emptyProtect) {
            this.emptyProtect = emptyProtect;
            return this;
        }
        public Boolean getEmptyProtect() {
            return this.emptyProtect;
        }

        public QueryConfigResponseBodyDataNacosRunningEnv setFenceEnabled(Boolean fenceEnabled) {
            this.fenceEnabled = fenceEnabled;
            return this;
        }
        public Boolean getFenceEnabled() {
            return this.fenceEnabled;
        }

        public QueryConfigResponseBodyDataNacosRunningEnv setFencePolicy(QueryConfigResponseBodyDataNacosRunningEnvFencePolicy fencePolicy) {
            this.fencePolicy = fencePolicy;
            return this;
        }
        public QueryConfigResponseBodyDataNacosRunningEnvFencePolicy getFencePolicy() {
            return this.fencePolicy;
        }

        public QueryConfigResponseBodyDataNacosRunningEnv setGrayAuth(String grayAuth) {
            this.grayAuth = grayAuth;
            return this;
        }
        public String getGrayAuth() {
            return this.grayAuth;
        }

    }

    public static class QueryConfigResponseBodyData extends TeaModel {
        /**
         * <p>The ZooKeeper SASL forced authentication switch.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AuthEnabled")
        public Boolean authEnabled;

        /**
         * <p>The reserved field.</p>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        @NameInMap("AutopurgePurgeInterval")
        public String autopurgePurgeInterval;

        /**
         * <p>The reserved field.</p>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        @NameInMap("AutopurgeSnapRetainCount")
        public String autopurgeSnapRetainCount;

        /**
         * <p>The cluster name.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("ClusterName")
        public String clusterName;

        /**
         * <p>The Nacos configuration. Specifies whether RAM authentication is enabled for the configuration center. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConfigAuthEnabled")
        public Boolean configAuthEnabled;

        /**
         * <p>The Nacos configuration. Specifies whether the configuration center of the current cluster supports Resource Access Management (RAM) authentication. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConfigAuthSupported")
        public Boolean configAuthSupported;

        /**
         * <p>The maximum content size for a single configuration, in KB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ConfigContentLimit")
        public Long configContentLimit;

        /**
         * <p>The Nacos configuration. Specifies whether configuration encryption is enabled in the configuration center of the current cluster. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConfigSecretEnabled")
        public Boolean configSecretEnabled;

        /**
         * <p>The Nacos configuration. Specifies whether the current cluster supports configuration encryption in the configuration center. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConfigSecretSupported")
        public Boolean configSecretSupported;

        /**
         * <p>Specifies whether the Nacos open source console is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConsoleUIEnabled")
        public Boolean consoleUIEnabled;

        /**
         * <p>Specifies whether four-letter-word commands are enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enable4lw")
        public Boolean enable4lw;

        /**
         * <p>Specifies whether to open port 8761 for Eureka protocol access. If this port is closed, applications cannot use the Eureka protocol for service registration and discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EurekaSupported")
        public Boolean eurekaSupported;

        /**
         * <p>The ZooKeeper parameter. Specifies whether TTL configuration is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ExtendedTypesEnable")
        public Boolean extendedTypesEnable;

        /**
         * <p>The ZooKeeper configuration. The maximum connection time for the instance, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("InitLimit")
        public String initLimit;

        /**
         * <p>The ZooKeeper configuration. The maximum amount of data for each node, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("JuteMaxbuffer")
        public String juteMaxbuffer;

        /**
         * <p>The reserved field.</p>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        @NameInMap("JvmFlagsCustom")
        public String jvmFlagsCustom;

        /**
         * <p>The Nacos configuration. Specifies whether MCP is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("MCPEnabled")
        public Boolean MCPEnabled;

        /**
         * <p>The Nacos configuration. Specifies whether MCP is supported. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("MCPSupported")
        public Boolean MCPSupported;

        /**
         * <p>The ZooKeeper configuration. The maximum number of connections between a single client and a single server. If this parameter is set to 0, no limit is imposed.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MaxClientCnxns")
        public String maxClientCnxns;

        /**
         * <p>The ZooKeeper configuration. The maximum timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("MaxSessionTimeout")
        public String maxSessionTimeout;

        /**
         * <p>The ZooKeeper configuration. The minimum timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("MinSessionTimeout")
        public String minSessionTimeout;

        /**
         * <p>The Nacos runtime configuration.</p>
         */
        @NameInMap("NacosRunningEnv")
        public QueryConfigResponseBodyDataNacosRunningEnv nacosRunningEnv;

        /**
         * <p>The Nacos configuration. Specifies whether RAM authentication is enabled for the registry center. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("NamingAuthEnabled")
        public Boolean namingAuthEnabled;

        /**
         * <p>The Nacos configuration. Specifies whether the current cluster supports RAM authentication for services. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NamingAuthSupported")
        public Boolean namingAuthSupported;

        /**
         * <p>The Nacos configuration. Specifies whether the current cluster supports service creation. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NamingCreateServiceSupported")
        public Boolean namingCreateServiceSupported;

        /**
         * <p>The ZooKeeper configuration. Specifies whether super permissions are enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("OpenSuperAcl")
        public Boolean openSuperAcl;

        /**
         * <p>The user password. This value is displayed when OpenSuperAcl is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>password</p>
         */
        @NameInMap("PassWord")
        public String passWord;

        /**
         * <p>Specifies whether the Prometheus service discovery protocol is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PrometheusSdProtocolEnabled")
        public String prometheusSdProtocolEnabled;

        /**
         * <p>Specifies whether the current cluster has been restarted and the new configuration is applied. Valid values:</p>
         * <ul>
         * <li>true: The restart succeeded.</li>
         * <li>false: The restart failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("RestartFlag")
        public Boolean restartFlag;

        /**
         * <p>The ZooKeeper configuration. The frequency of generating snapshots.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("SnapshotCount")
        public String snapshotCount;

        /**
         * <p>The ZooKeeper configuration. The connection timeout period for the instance, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("SyncLimit")
        public String syncLimit;

        /**
         * <p>MSE Nacos supports TLS encryption in transit starting from version 2.1.2.1. You must upgrade nacos-client to version 2.2.1 or later. After TLS is enabled, performance decreases by about 10%. Evaluate the system capacity properly. For operation guidelines, refer to Nacos TLS encryption in transit.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("TLSEnabled")
        public Boolean TLSEnabled;

        /**
         * <p>The ZooKeeper configuration. A time unit in the engine. The default value is 2000 milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2000</p>
         */
        @NameInMap("TickTime")
        public String tickTime;

        /**
         * <p>The username. This value is displayed when OpenSuperAcl is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static QueryConfigResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryConfigResponseBodyData self = new QueryConfigResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryConfigResponseBodyData setAuthEnabled(Boolean authEnabled) {
            this.authEnabled = authEnabled;
            return this;
        }
        public Boolean getAuthEnabled() {
            return this.authEnabled;
        }

        public QueryConfigResponseBodyData setAutopurgePurgeInterval(String autopurgePurgeInterval) {
            this.autopurgePurgeInterval = autopurgePurgeInterval;
            return this;
        }
        public String getAutopurgePurgeInterval() {
            return this.autopurgePurgeInterval;
        }

        public QueryConfigResponseBodyData setAutopurgeSnapRetainCount(String autopurgeSnapRetainCount) {
            this.autopurgeSnapRetainCount = autopurgeSnapRetainCount;
            return this;
        }
        public String getAutopurgeSnapRetainCount() {
            return this.autopurgeSnapRetainCount;
        }

        public QueryConfigResponseBodyData setClusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }
        public String getClusterName() {
            return this.clusterName;
        }

        public QueryConfigResponseBodyData setConfigAuthEnabled(Boolean configAuthEnabled) {
            this.configAuthEnabled = configAuthEnabled;
            return this;
        }
        public Boolean getConfigAuthEnabled() {
            return this.configAuthEnabled;
        }

        public QueryConfigResponseBodyData setConfigAuthSupported(Boolean configAuthSupported) {
            this.configAuthSupported = configAuthSupported;
            return this;
        }
        public Boolean getConfigAuthSupported() {
            return this.configAuthSupported;
        }

        public QueryConfigResponseBodyData setConfigContentLimit(Long configContentLimit) {
            this.configContentLimit = configContentLimit;
            return this;
        }
        public Long getConfigContentLimit() {
            return this.configContentLimit;
        }

        public QueryConfigResponseBodyData setConfigSecretEnabled(Boolean configSecretEnabled) {
            this.configSecretEnabled = configSecretEnabled;
            return this;
        }
        public Boolean getConfigSecretEnabled() {
            return this.configSecretEnabled;
        }

        public QueryConfigResponseBodyData setConfigSecretSupported(Boolean configSecretSupported) {
            this.configSecretSupported = configSecretSupported;
            return this;
        }
        public Boolean getConfigSecretSupported() {
            return this.configSecretSupported;
        }

        public QueryConfigResponseBodyData setConsoleUIEnabled(Boolean consoleUIEnabled) {
            this.consoleUIEnabled = consoleUIEnabled;
            return this;
        }
        public Boolean getConsoleUIEnabled() {
            return this.consoleUIEnabled;
        }

        public QueryConfigResponseBodyData setEnable4lw(Boolean enable4lw) {
            this.enable4lw = enable4lw;
            return this;
        }
        public Boolean getEnable4lw() {
            return this.enable4lw;
        }

        public QueryConfigResponseBodyData setEurekaSupported(Boolean eurekaSupported) {
            this.eurekaSupported = eurekaSupported;
            return this;
        }
        public Boolean getEurekaSupported() {
            return this.eurekaSupported;
        }

        public QueryConfigResponseBodyData setExtendedTypesEnable(Boolean extendedTypesEnable) {
            this.extendedTypesEnable = extendedTypesEnable;
            return this;
        }
        public Boolean getExtendedTypesEnable() {
            return this.extendedTypesEnable;
        }

        public QueryConfigResponseBodyData setInitLimit(String initLimit) {
            this.initLimit = initLimit;
            return this;
        }
        public String getInitLimit() {
            return this.initLimit;
        }

        public QueryConfigResponseBodyData setJuteMaxbuffer(String juteMaxbuffer) {
            this.juteMaxbuffer = juteMaxbuffer;
            return this;
        }
        public String getJuteMaxbuffer() {
            return this.juteMaxbuffer;
        }

        public QueryConfigResponseBodyData setJvmFlagsCustom(String jvmFlagsCustom) {
            this.jvmFlagsCustom = jvmFlagsCustom;
            return this;
        }
        public String getJvmFlagsCustom() {
            return this.jvmFlagsCustom;
        }

        public QueryConfigResponseBodyData setMCPEnabled(Boolean MCPEnabled) {
            this.MCPEnabled = MCPEnabled;
            return this;
        }
        public Boolean getMCPEnabled() {
            return this.MCPEnabled;
        }

        public QueryConfigResponseBodyData setMCPSupported(Boolean MCPSupported) {
            this.MCPSupported = MCPSupported;
            return this;
        }
        public Boolean getMCPSupported() {
            return this.MCPSupported;
        }

        public QueryConfigResponseBodyData setMaxClientCnxns(String maxClientCnxns) {
            this.maxClientCnxns = maxClientCnxns;
            return this;
        }
        public String getMaxClientCnxns() {
            return this.maxClientCnxns;
        }

        public QueryConfigResponseBodyData setMaxSessionTimeout(String maxSessionTimeout) {
            this.maxSessionTimeout = maxSessionTimeout;
            return this;
        }
        public String getMaxSessionTimeout() {
            return this.maxSessionTimeout;
        }

        public QueryConfigResponseBodyData setMinSessionTimeout(String minSessionTimeout) {
            this.minSessionTimeout = minSessionTimeout;
            return this;
        }
        public String getMinSessionTimeout() {
            return this.minSessionTimeout;
        }

        public QueryConfigResponseBodyData setNacosRunningEnv(QueryConfigResponseBodyDataNacosRunningEnv nacosRunningEnv) {
            this.nacosRunningEnv = nacosRunningEnv;
            return this;
        }
        public QueryConfigResponseBodyDataNacosRunningEnv getNacosRunningEnv() {
            return this.nacosRunningEnv;
        }

        public QueryConfigResponseBodyData setNamingAuthEnabled(Boolean namingAuthEnabled) {
            this.namingAuthEnabled = namingAuthEnabled;
            return this;
        }
        public Boolean getNamingAuthEnabled() {
            return this.namingAuthEnabled;
        }

        public QueryConfigResponseBodyData setNamingAuthSupported(Boolean namingAuthSupported) {
            this.namingAuthSupported = namingAuthSupported;
            return this;
        }
        public Boolean getNamingAuthSupported() {
            return this.namingAuthSupported;
        }

        public QueryConfigResponseBodyData setNamingCreateServiceSupported(Boolean namingCreateServiceSupported) {
            this.namingCreateServiceSupported = namingCreateServiceSupported;
            return this;
        }
        public Boolean getNamingCreateServiceSupported() {
            return this.namingCreateServiceSupported;
        }

        public QueryConfigResponseBodyData setOpenSuperAcl(Boolean openSuperAcl) {
            this.openSuperAcl = openSuperAcl;
            return this;
        }
        public Boolean getOpenSuperAcl() {
            return this.openSuperAcl;
        }

        public QueryConfigResponseBodyData setPassWord(String passWord) {
            this.passWord = passWord;
            return this;
        }
        public String getPassWord() {
            return this.passWord;
        }

        public QueryConfigResponseBodyData setPrometheusSdProtocolEnabled(String prometheusSdProtocolEnabled) {
            this.prometheusSdProtocolEnabled = prometheusSdProtocolEnabled;
            return this;
        }
        public String getPrometheusSdProtocolEnabled() {
            return this.prometheusSdProtocolEnabled;
        }

        public QueryConfigResponseBodyData setRestartFlag(Boolean restartFlag) {
            this.restartFlag = restartFlag;
            return this;
        }
        public Boolean getRestartFlag() {
            return this.restartFlag;
        }

        public QueryConfigResponseBodyData setSnapshotCount(String snapshotCount) {
            this.snapshotCount = snapshotCount;
            return this;
        }
        public String getSnapshotCount() {
            return this.snapshotCount;
        }

        public QueryConfigResponseBodyData setSyncLimit(String syncLimit) {
            this.syncLimit = syncLimit;
            return this;
        }
        public String getSyncLimit() {
            return this.syncLimit;
        }

        public QueryConfigResponseBodyData setTLSEnabled(Boolean TLSEnabled) {
            this.TLSEnabled = TLSEnabled;
            return this;
        }
        public Boolean getTLSEnabled() {
            return this.TLSEnabled;
        }

        public QueryConfigResponseBodyData setTickTime(String tickTime) {
            this.tickTime = tickTime;
            return this;
        }
        public String getTickTime() {
            return this.tickTime;
        }

        public QueryConfigResponseBodyData setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

}
