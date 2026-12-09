// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyDnsRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a6f35c0ff7****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The list of mappings between hostnames and IP addresses.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("HostAliases")
    public java.util.List<ModifyDnsRequestHostAliases> hostAliases;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region ID of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyDnsRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDnsRequest self = new ModifyDnsRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDnsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ModifyDnsRequest setHostAliases(java.util.List<ModifyDnsRequestHostAliases> hostAliases) {
        this.hostAliases = hostAliases;
        return this;
    }
    public java.util.List<ModifyDnsRequestHostAliases> getHostAliases() {
        return this.hostAliases;
    }

    public ModifyDnsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyDnsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class ModifyDnsRequestHostAliases extends TeaModel {
        /**
         * <p>The list of hostnames mapped to the IP address.</p>
         */
        @NameInMap("HostNames")
        public java.util.List<String> hostNames;

        /**
         * <p>The IP address corresponding to the hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.20</p>
         */
        @NameInMap("Ip")
        public String ip;

        public static ModifyDnsRequestHostAliases build(java.util.Map<String, ?> map) throws Exception {
            ModifyDnsRequestHostAliases self = new ModifyDnsRequestHostAliases();
            return TeaModel.build(map, self);
        }

        public ModifyDnsRequestHostAliases setHostNames(java.util.List<String> hostNames) {
            this.hostNames = hostNames;
            return this;
        }
        public java.util.List<String> getHostNames() {
            return this.hostNames;
        }

        public ModifyDnsRequestHostAliases setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

    }

}
