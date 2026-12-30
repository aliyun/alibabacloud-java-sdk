// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class CreateLivyComputeRequest extends TeaModel {
    /**
     * <p>The authentication method.</p>
     * 
     * <strong>example:</strong>
     * <p>Token</p>
     */
    @NameInMap("authType")
    public String authType;

    /**
     * <p>The auto-start configuration.</p>
     */
    @NameInMap("autoStartConfiguration")
    public CreateLivyComputeRequestAutoStartConfiguration autoStartConfiguration;

    /**
     * <p>The auto-stop configuration.</p>
     */
    @NameInMap("autoStopConfiguration")
    public CreateLivyComputeRequestAutoStopConfiguration autoStopConfiguration;

    /**
     * <p>The number of CPU cores for the Livy server. Valid values:</p>
     * <ul>
     * <li>1</li>
     * <li>2</li>
     * <li>4</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("cpuLimit")
    public String cpuLimit;

    /**
     * <p>The Spark DPI engine version number.</p>
     * 
     * <strong>example:</strong>
     * <p>esr-4.3.0 (Spark 3.5.2, Scala 2.12)</p>
     */
    @NameInMap("displayReleaseVersion")
    public String displayReleaseVersion;

    /**
     * <p>The status of the public endpoint switch.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enablePublic")
    public Boolean enablePublic;

    /**
     * <p>The runtime environment ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ev-ctfq0fem1hkhgv4hapng</p>
     */
    @NameInMap("environmentId")
    public String environmentId;

    /**
     * <p>Specifies whether to enable Fusion engine acceleration.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("fusion")
    public Boolean fusion;

    /**
     * <p>The Livy DPI engine version. This is a new parameter used to override the original livyVersion parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>0.9.0</p>
     */
    @NameInMap("livyReleaseVersion")
    public String livyReleaseVersion;

    /**
     * <p>The Livy gateway configuration in JSON format. The following files are supported:</p>
     * <ul>
     * <li>sparkDefaultsConf</li>
     * <li>sparkBlackListConf</li>
     * <li>livyConf</li>
     * <li>livyClientConf</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;sparkDefaultsConf&quot;: &quot;spark.driver.cores     1\\nspark.driver.memory    4g\\nspark.executor.cores   1\\nspark.executor.memory  4g\\n&quot;,
     *   &quot;sparkBlackListConf&quot;: &quot;spark.driver.cores\\nspark.driver.memory&quot;,
     *   &quot;livyConf&quot;: &quot;livy.server.session.timeout  1h\\n&quot;,
     *   &quot;livyClientConf&quot;: &quot;livy.rsc.sql.num-rows  1000\\n&quot;
     * }</p>
     */
    @NameInMap("livyServerConf")
    public String livyServerConf;

    /**
     * <p>The Livy version.</p>
     * 
     * <strong>example:</strong>
     * <p>0.8.0</p>
     */
    @NameInMap("livyVersion")
    public String livyVersion;

    /**
     * <p>The memory size of the Livy server. Valid values:</p>
     * <ul>
     * <li>4Gi</li>
     * <li>8Gi</li>
     * <li>16Gi</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>4Gi</p>
     */
    @NameInMap("memoryLimit")
    public String memoryLimit;

    /**
     * <p>The name of the Livy gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>testGateway</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The name of the network connectivity.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("networkName")
    public String networkName;

    /**
     * <p>The name of the submission queue.</p>
     * 
     * <strong>example:</strong>
     * <p>root_queue</p>
     */
    @NameInMap("queueName")
    public String queueName;

    /**
     * <p><strong>[Deprecated]</strong> The Spark DPI engine version number. Use displayReleaseVersion instead.</p>
     * 
     * <strong>example:</strong>
     * <p>esr-4.3.0 (Spark 3.5.2, Scala 2.12, Java Runtime)</p>
     */
    @NameInMap("releaseVersion")
    public String releaseVersion;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static CreateLivyComputeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLivyComputeRequest self = new CreateLivyComputeRequest();
        return TeaModel.build(map, self);
    }

    public CreateLivyComputeRequest setAuthType(String authType) {
        this.authType = authType;
        return this;
    }
    public String getAuthType() {
        return this.authType;
    }

    public CreateLivyComputeRequest setAutoStartConfiguration(CreateLivyComputeRequestAutoStartConfiguration autoStartConfiguration) {
        this.autoStartConfiguration = autoStartConfiguration;
        return this;
    }
    public CreateLivyComputeRequestAutoStartConfiguration getAutoStartConfiguration() {
        return this.autoStartConfiguration;
    }

    public CreateLivyComputeRequest setAutoStopConfiguration(CreateLivyComputeRequestAutoStopConfiguration autoStopConfiguration) {
        this.autoStopConfiguration = autoStopConfiguration;
        return this;
    }
    public CreateLivyComputeRequestAutoStopConfiguration getAutoStopConfiguration() {
        return this.autoStopConfiguration;
    }

    public CreateLivyComputeRequest setCpuLimit(String cpuLimit) {
        this.cpuLimit = cpuLimit;
        return this;
    }
    public String getCpuLimit() {
        return this.cpuLimit;
    }

    public CreateLivyComputeRequest setDisplayReleaseVersion(String displayReleaseVersion) {
        this.displayReleaseVersion = displayReleaseVersion;
        return this;
    }
    public String getDisplayReleaseVersion() {
        return this.displayReleaseVersion;
    }

    public CreateLivyComputeRequest setEnablePublic(Boolean enablePublic) {
        this.enablePublic = enablePublic;
        return this;
    }
    public Boolean getEnablePublic() {
        return this.enablePublic;
    }

    public CreateLivyComputeRequest setEnvironmentId(String environmentId) {
        this.environmentId = environmentId;
        return this;
    }
    public String getEnvironmentId() {
        return this.environmentId;
    }

    public CreateLivyComputeRequest setFusion(Boolean fusion) {
        this.fusion = fusion;
        return this;
    }
    public Boolean getFusion() {
        return this.fusion;
    }

    public CreateLivyComputeRequest setLivyReleaseVersion(String livyReleaseVersion) {
        this.livyReleaseVersion = livyReleaseVersion;
        return this;
    }
    public String getLivyReleaseVersion() {
        return this.livyReleaseVersion;
    }

    public CreateLivyComputeRequest setLivyServerConf(String livyServerConf) {
        this.livyServerConf = livyServerConf;
        return this;
    }
    public String getLivyServerConf() {
        return this.livyServerConf;
    }

    public CreateLivyComputeRequest setLivyVersion(String livyVersion) {
        this.livyVersion = livyVersion;
        return this;
    }
    public String getLivyVersion() {
        return this.livyVersion;
    }

    public CreateLivyComputeRequest setMemoryLimit(String memoryLimit) {
        this.memoryLimit = memoryLimit;
        return this;
    }
    public String getMemoryLimit() {
        return this.memoryLimit;
    }

    public CreateLivyComputeRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateLivyComputeRequest setNetworkName(String networkName) {
        this.networkName = networkName;
        return this;
    }
    public String getNetworkName() {
        return this.networkName;
    }

    public CreateLivyComputeRequest setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }
    public String getQueueName() {
        return this.queueName;
    }

    public CreateLivyComputeRequest setReleaseVersion(String releaseVersion) {
        this.releaseVersion = releaseVersion;
        return this;
    }
    public String getReleaseVersion() {
        return this.releaseVersion;
    }

    public CreateLivyComputeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class CreateLivyComputeRequestAutoStartConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to automatically start the gateway after creation. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        public static CreateLivyComputeRequestAutoStartConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateLivyComputeRequestAutoStartConfiguration self = new CreateLivyComputeRequestAutoStartConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateLivyComputeRequestAutoStartConfiguration setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

    }

    public static class CreateLivyComputeRequestAutoStopConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to automatically stop the gateway. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The number of idle minutes after which the Livy gateway is automatically stopped.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("idleTimeoutMinutes")
        public Long idleTimeoutMinutes;

        public static CreateLivyComputeRequestAutoStopConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateLivyComputeRequestAutoStopConfiguration self = new CreateLivyComputeRequestAutoStopConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateLivyComputeRequestAutoStopConfiguration setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public CreateLivyComputeRequestAutoStopConfiguration setIdleTimeoutMinutes(Long idleTimeoutMinutes) {
            this.idleTimeoutMinutes = idleTimeoutMinutes;
            return this;
        }
        public Long getIdleTimeoutMinutes() {
            return this.idleTimeoutMinutes;
        }

    }

}
