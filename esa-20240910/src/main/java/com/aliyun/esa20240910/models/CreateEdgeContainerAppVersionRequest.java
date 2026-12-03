// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateEdgeContainerAppVersionRequest extends TeaModel {
    /**
     * <p>The application ID. You can call the <a href="~~ListEdgeContainerApps~~">ListEdgeContainerApps</a> operation to obtain the application ID.</p>
     * <blockquote>
     * <p>Notice: 1) Your account must be subscribed to an ESA plan that includes the Edge Container feature. 2) You must call CreateEdgeContainerApp to create an application and obtain the AppId. 3) A complete call chain example is provided (CreateEdgeContainerApp → ListEdgeContainerApps → CreateEdgeContainerAppVersion).</notice></p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>app-88068867578379****</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <p>The container group to be deployed for this version, which includes specific image information. The image information consists of the image address, startup command, arguments, environment variables, and probe rules. Multiple images are supported and structured as a JSON array.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *       {
     *             &quot;Name&quot;: &quot;container1&quot;,
     *             &quot;Image&quot;: &quot;image1&quot;,
     *             &quot;Spec&quot;: &quot;1C2G&quot;,
     *             &quot;Command&quot;: &quot;/bin/sh&quot;,
     *             &quot;Args&quot;: &quot;-c hello&quot;,
     *             &quot;ProbeType&quot;: &quot;tcpSocket&quot;,
     *             &quot;ProbeContent&quot;: &quot;{&quot;Port&quot;:8080}&quot;
     *       },
     *       {
     *             &quot;Name&quot;: &quot;container2&quot;,
     *             &quot;Image&quot;: &quot;image2&quot;,
     *             &quot;Spec&quot;: &quot;2C4G&quot;,
     *             &quot;ProbeType&quot;: &quot;httpGet&quot;,
     *             &quot;ProbeContent&quot;: &quot;{&quot;Path&quot;:&quot;/&quot;,&quot;Port&quot;:80,&quot;InitialDelaySeconds&quot;:10}&quot;
     *       }
     * ]</p>
     */
    @NameInMap("Containers")
    public java.util.List<CreateEdgeContainerAppVersionRequestContainers> containers;

    /**
     * <p>The version name. The name must be <strong>6 to 128</strong> characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>verson1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>test app</p>
     */
    @NameInMap("Remarks")
    public String remarks;

    public static CreateEdgeContainerAppVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEdgeContainerAppVersionRequest self = new CreateEdgeContainerAppVersionRequest();
        return TeaModel.build(map, self);
    }

    public CreateEdgeContainerAppVersionRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public CreateEdgeContainerAppVersionRequest setContainers(java.util.List<CreateEdgeContainerAppVersionRequestContainers> containers) {
        this.containers = containers;
        return this;
    }
    public java.util.List<CreateEdgeContainerAppVersionRequestContainers> getContainers() {
        return this.containers;
    }

    public CreateEdgeContainerAppVersionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateEdgeContainerAppVersionRequest setRemarks(String remarks) {
        this.remarks = remarks;
        return this;
    }
    public String getRemarks() {
        return this.remarks;
    }

    public static class CreateEdgeContainerAppVersionRequestContainersACRImageInfo extends TeaModel {
        /**
         * <p>The domain name of the ACR image.</p>
         * 
         * <strong>example:</strong>
         * <p>1500.***.net</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The ACR instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>xcdn-9axbo****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>Specifies whether the image is an enterprise edition image.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsEnterpriseRegistry")
        public Boolean isEnterpriseRegistry;

        /**
         * <p>The list of regions for the ACR instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The repository ID of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>crr-h1ghghu60ct****</p>
         */
        @NameInMap("RepoId")
        public String repoId;

        /**
         * <p>The name of the image repository.</p>
         * 
         * <strong>example:</strong>
         * <p>test_71</p>
         */
        @NameInMap("RepoName")
        public String repoName;

        /**
         * <p>The namespace name of the image repository.</p>
         * 
         * <strong>example:</strong>
         * <p>safeline</p>
         */
        @NameInMap("RepoNamespace")
        public String repoNamespace;

        /**
         * <p>The tag of the ACR image.</p>
         * 
         * <strong>example:</strong>
         * <p>3.40.2</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The tag URL of the ACR image.</p>
         */
        @NameInMap("TagUrl")
        public String tagUrl;

        public static CreateEdgeContainerAppVersionRequestContainersACRImageInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateEdgeContainerAppVersionRequestContainersACRImageInfo self = new CreateEdgeContainerAppVersionRequestContainersACRImageInfo();
            return TeaModel.build(map, self);
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setIsEnterpriseRegistry(Boolean isEnterpriseRegistry) {
            this.isEnterpriseRegistry = isEnterpriseRegistry;
            return this;
        }
        public Boolean getIsEnterpriseRegistry() {
            return this.isEnterpriseRegistry;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setRepoId(String repoId) {
            this.repoId = repoId;
            return this;
        }
        public String getRepoId() {
            return this.repoId;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setRepoName(String repoName) {
            this.repoName = repoName;
            return this;
        }
        public String getRepoName() {
            return this.repoName;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setRepoNamespace(String repoNamespace) {
            this.repoNamespace = repoNamespace;
            return this;
        }
        public String getRepoNamespace() {
            return this.repoNamespace;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo setTagUrl(String tagUrl) {
            this.tagUrl = tagUrl;
            return this;
        }
        public String getTagUrl() {
            return this.tagUrl;
        }

    }

    public static class CreateEdgeContainerAppVersionRequestContainersProbeContent extends TeaModel {
        /**
         * <p>The probe command for the exec type.</p>
         * 
         * <strong>example:</strong>
         * <p>echo ok</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The number of consecutive failed container health checks.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("FailureThreshold")
        public Integer failureThreshold;

        /**
         * <p>The domain name for the health check.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.rewrite.com">www.rewrite.com</a></p>
         */
        @NameInMap("Host")
        public String host;

        /**
         * <p>The HTTP request headers.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Content-Type&quot;:&quot;application/json&quot;}]</p>
         */
        @NameInMap("HttpHeaders")
        public String httpHeaders;

        /**
         * <p>The initial delay time for the container probe. Unit: seconds. For example, a value of 5 indicates that the initial delay time is set to 5 seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("InitialDelaySeconds")
        public Integer initialDelaySeconds;

        /**
         * <p>The path for the container health check.</p>
         * 
         * <strong>example:</strong>
         * <p>/</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The interval for the container health check. Unit: seconds. For example, a value of 5 indicates that the health check interval is set to 5 seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodSeconds")
        public Integer periodSeconds;

        /**
         * <p>The port for the container health check.</p>
         * 
         * <strong>example:</strong>
         * <p>9991</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The request protocol for the health check.</p>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("Scheme")
        public String scheme;

        /**
         * <p>The number of consecutive successful health checks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SuccessThreshold")
        public Integer successThreshold;

        /**
         * <p>The timeout period for the container health check. Unit: seconds. For example, a value of 5 indicates that the timeout period is set to 5 seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TimeoutSeconds")
        public Integer timeoutSeconds;

        public static CreateEdgeContainerAppVersionRequestContainersProbeContent build(java.util.Map<String, ?> map) throws Exception {
            CreateEdgeContainerAppVersionRequestContainersProbeContent self = new CreateEdgeContainerAppVersionRequestContainersProbeContent();
            return TeaModel.build(map, self);
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setFailureThreshold(Integer failureThreshold) {
            this.failureThreshold = failureThreshold;
            return this;
        }
        public Integer getFailureThreshold() {
            return this.failureThreshold;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setHttpHeaders(String httpHeaders) {
            this.httpHeaders = httpHeaders;
            return this;
        }
        public String getHttpHeaders() {
            return this.httpHeaders;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setInitialDelaySeconds(Integer initialDelaySeconds) {
            this.initialDelaySeconds = initialDelaySeconds;
            return this;
        }
        public Integer getInitialDelaySeconds() {
            return this.initialDelaySeconds;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setPeriodSeconds(Integer periodSeconds) {
            this.periodSeconds = periodSeconds;
            return this;
        }
        public Integer getPeriodSeconds() {
            return this.periodSeconds;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setScheme(String scheme) {
            this.scheme = scheme;
            return this;
        }
        public String getScheme() {
            return this.scheme;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setSuccessThreshold(Integer successThreshold) {
            this.successThreshold = successThreshold;
            return this;
        }
        public Integer getSuccessThreshold() {
            return this.successThreshold;
        }

        public CreateEdgeContainerAppVersionRequestContainersProbeContent setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

    public static class CreateEdgeContainerAppVersionRequestContainers extends TeaModel {
        /**
         * <p>The ACR image information.</p>
         */
        @NameInMap("ACRImageInfo")
        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo ACRImageInfo;

        /**
         * <p>The startup arguments. Separate multiple arguments with spaces.</p>
         * 
         * <strong>example:</strong>
         * <p>-a</p>
         */
        @NameInMap("Args")
        public String args;

        /**
         * <p>The command to run. This indicates the startup command. Separate multiple commands with spaces.</p>
         * 
         * <strong>example:</strong>
         * <p>nginx</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The environment variables. Format: key1=val1,key2=val2.</p>
         * 
         * <strong>example:</strong>
         * <p>VITE_APP_TITLE=My App</p>
         */
        @NameInMap("EnvVariables")
        public String envVariables;

        /**
         * <p>The image address.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>registry-vpc.cn-shenzhen.aliyuncs.com/lihe<strong><strong>h/ea</strong></strong>ts_serv**<strong>am:3.</strong></p>
         */
        @NameInMap("Image")
        public String image;

        /**
         * <p>Specifies whether the image is an ACR image.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsACRImage")
        public Boolean isACRImage;

        /**
         * <p>The container name. The name must be unique within the same container group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>lxg-demo-er</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The command to execute before the container starts. This indicates the command executed before the service starts. Separate multiple parts with spaces. It is generally used for initialization operations.</p>
         * 
         * <strong>example:</strong>
         * <p>sh poststart.sh &quot;echo hello world&quot;</p>
         */
        @NameInMap("PostStart")
        public String postStart;

        /**
         * <p>The command to execute before the container stops. This indicates the command executed after startup. Separate multiple parts with spaces. It is executed before the service exits and is generally used for cleanup operations before exit.</p>
         * 
         * <strong>example:</strong>
         * <p>sh prestop.sh &quot;echo hello world&quot;</p>
         */
        @NameInMap("PreStop")
        public String preStop;

        /**
         * <p>The content of the container health probe.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>For specific fields, refer to the official Kubernetes readiness probe definition</p>
         */
        @NameInMap("ProbeContent")
        public CreateEdgeContainerAppVersionRequestContainersProbeContent probeContent;

        /**
         * <p>The probe type. Valid values:</p>
         * <ul>
         * <li><strong>exec</strong>: Command-based.</li>
         * <li><strong>tcpSocket</strong>: TCP socket-based.</li>
         * <li><strong>httpGet</strong>: HTTP GET-based.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>exec</p>
         */
        @NameInMap("ProbeType")
        public String probeType;

        /**
         * <p>The container specifications. This indicates the computing power specifications. Valid values: 1C2G, 2C4G, 2C8G, 4C8G, 4C16G, 8C16G, and 8C32G.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1C2G</p>
         */
        @NameInMap("Spec")
        public String spec;

        /**
         * <p>The storage information. This indicates the storage space. Valid values: 0.5G, 10G, 20G, and 30G.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5G</p>
         */
        @NameInMap("Storage")
        public String storage;

        public static CreateEdgeContainerAppVersionRequestContainers build(java.util.Map<String, ?> map) throws Exception {
            CreateEdgeContainerAppVersionRequestContainers self = new CreateEdgeContainerAppVersionRequestContainers();
            return TeaModel.build(map, self);
        }

        public CreateEdgeContainerAppVersionRequestContainers setACRImageInfo(CreateEdgeContainerAppVersionRequestContainersACRImageInfo ACRImageInfo) {
            this.ACRImageInfo = ACRImageInfo;
            return this;
        }
        public CreateEdgeContainerAppVersionRequestContainersACRImageInfo getACRImageInfo() {
            return this.ACRImageInfo;
        }

        public CreateEdgeContainerAppVersionRequestContainers setArgs(String args) {
            this.args = args;
            return this;
        }
        public String getArgs() {
            return this.args;
        }

        public CreateEdgeContainerAppVersionRequestContainers setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public CreateEdgeContainerAppVersionRequestContainers setEnvVariables(String envVariables) {
            this.envVariables = envVariables;
            return this;
        }
        public String getEnvVariables() {
            return this.envVariables;
        }

        public CreateEdgeContainerAppVersionRequestContainers setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public CreateEdgeContainerAppVersionRequestContainers setIsACRImage(Boolean isACRImage) {
            this.isACRImage = isACRImage;
            return this;
        }
        public Boolean getIsACRImage() {
            return this.isACRImage;
        }

        public CreateEdgeContainerAppVersionRequestContainers setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateEdgeContainerAppVersionRequestContainers setPostStart(String postStart) {
            this.postStart = postStart;
            return this;
        }
        public String getPostStart() {
            return this.postStart;
        }

        public CreateEdgeContainerAppVersionRequestContainers setPreStop(String preStop) {
            this.preStop = preStop;
            return this;
        }
        public String getPreStop() {
            return this.preStop;
        }

        public CreateEdgeContainerAppVersionRequestContainers setProbeContent(CreateEdgeContainerAppVersionRequestContainersProbeContent probeContent) {
            this.probeContent = probeContent;
            return this;
        }
        public CreateEdgeContainerAppVersionRequestContainersProbeContent getProbeContent() {
            return this.probeContent;
        }

        public CreateEdgeContainerAppVersionRequestContainers setProbeType(String probeType) {
            this.probeType = probeType;
            return this;
        }
        public String getProbeType() {
            return this.probeType;
        }

        public CreateEdgeContainerAppVersionRequestContainers setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

        public CreateEdgeContainerAppVersionRequestContainers setStorage(String storage) {
            this.storage = storage;
            return this;
        }
        public String getStorage() {
            return this.storage;
        }

    }

}
