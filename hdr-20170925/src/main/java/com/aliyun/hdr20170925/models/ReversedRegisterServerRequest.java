// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class ReversedRegisterServerRequest extends TeaModel {
    /**
     * <p>The agent version.</p>
     * 
     * <strong>example:</strong>
     * <p>3.7.3</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>The boot mode.</p>
     * 
     * <strong>example:</strong>
     * <p>bios</p>
     */
    @NameInMap("BootMode")
    public String bootMode;

    /**
     * <p>The number of CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Cpu")
    public Integer cpu;

    /**
     * <p>The disk information.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;/dev/vda&quot;,&quot;boot&quot;:true,&quot;size&quot;:21474836480}]</p>
     */
    @NameInMap("Disks")
    public String disks;

    /**
     * <p>The ID of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0004ka624vrxrkwvnerl</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The internal IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("IpAddress")
    public String ipAddress;

    /**
     * <p>The memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>4294967295</p>
     */
    @NameInMap("Memory")
    public Long memory;

    /**
     * <p>The operating system details.</p>
     * 
     * <strong>example:</strong>
     * <p>CentOS;7.8.2003</p>
     */
    @NameInMap("OsDetail")
    public String osDetail;

    /**
     * <p>The operating system type.</p>
     * 
     * <strong>example:</strong>
     * <p>linux</p>
     */
    @NameInMap("OsType")
    public String osType;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000ikcyl8ucxtxl5f7pi</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    /**
     * <p>The UID of the Alibaba Cloud account to which the protected instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("UserUid")
    public Long userUid;

    /**
     * <p>The data volume information.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;capacity&quot;:21473787904,&quot;fsType&quot;:&quot;ext4&quot;,&quot;label&quot;:&quot;&quot;,&quot;used&quot;:-1}]</p>
     */
    @NameInMap("Volumes")
    public String volumes;

    public static ReversedRegisterServerRequest build(java.util.Map<String, ?> map) throws Exception {
        ReversedRegisterServerRequest self = new ReversedRegisterServerRequest();
        return TeaModel.build(map, self);
    }

    public ReversedRegisterServerRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public ReversedRegisterServerRequest setBootMode(String bootMode) {
        this.bootMode = bootMode;
        return this;
    }
    public String getBootMode() {
        return this.bootMode;
    }

    public ReversedRegisterServerRequest setCpu(Integer cpu) {
        this.cpu = cpu;
        return this;
    }
    public Integer getCpu() {
        return this.cpu;
    }

    public ReversedRegisterServerRequest setDisks(String disks) {
        this.disks = disks;
        return this;
    }
    public String getDisks() {
        return this.disks;
    }

    public ReversedRegisterServerRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ReversedRegisterServerRequest setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public ReversedRegisterServerRequest setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }
    public String getIpAddress() {
        return this.ipAddress;
    }

    public ReversedRegisterServerRequest setMemory(Long memory) {
        this.memory = memory;
        return this;
    }
    public Long getMemory() {
        return this.memory;
    }

    public ReversedRegisterServerRequest setOsDetail(String osDetail) {
        this.osDetail = osDetail;
        return this;
    }
    public String getOsDetail() {
        return this.osDetail;
    }

    public ReversedRegisterServerRequest setOsType(String osType) {
        this.osType = osType;
        return this;
    }
    public String getOsType() {
        return this.osType;
    }

    public ReversedRegisterServerRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ReversedRegisterServerRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

    public ReversedRegisterServerRequest setUserUid(Long userUid) {
        this.userUid = userUid;
        return this;
    }
    public Long getUserUid() {
        return this.userUid;
    }

    public ReversedRegisterServerRequest setVolumes(String volumes) {
        this.volumes = volumes;
        return this;
    }
    public String getVolumes() {
        return this.volumes;
    }

}
