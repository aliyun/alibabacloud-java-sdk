// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateHoneypotProbeBindRequest extends TeaModel {
    /**
     * <p>The unique ID of the bound service.</p>
     * 
     * <strong>example:</strong>
     * <p>f52e8624-e43c-473c-8312-e0fed384****</p>
     */
    @NameInMap("BindId")
    public String bindId;

    /**
     * <p>The list of bound ports.</p>
     */
    @NameInMap("BindPortList")
    public java.util.List<UpdateHoneypotProbeBindRequestBindPortList> bindPortList;

    /**
     * <p>The service binding type. Valid values:</p>
     * <ul>
     * <li><strong>forward_honey</strong>: Forward to a honeypot.</li>
     * <li><strong>scan_port</strong>: Listen for scans.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>forward_honey</p>
     */
    @NameInMap("BindType")
    public String bindType;

    /**
     * <p>The page number of the returned page. Pages start from page <strong>1</strong>. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The ID of the honeypot.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListHoneypot~~">ListHoneypot</a> operation to obtain this value.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>dba7d44775be8e0e5888ee3b1a62554a93d2512247cabc38ddeac17a3b3f****</p>
     */
    @NameInMap("HoneypotId")
    public String honeypotId;

    /**
     * <p>The ID of the probe service port.</p>
     * 
     * <strong>example:</strong>
     * <p>1906</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The language of the request and response. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return on each page in a paged query. Default value: 20. If you leave this parameter empty, 20 entries are returned during paging.</p>
     * <blockquote>
     * <p>Specify a value for PageSize.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The listening port range.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;tcp&quot;:&quot;1-65535&quot;,&quot;udp&quot;:&quot;1-65535&quot;}</p>
     */
    @NameInMap("Ports")
    public String ports;

    /**
     * <p>The ID of the probe.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListHoneypotProbe~~">ListHoneypotProbe</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>36bad711-d1ac-4419-ac68-c1aa280f****</p>
     */
    @NameInMap("ProbeId")
    public String probeId;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of listening IP addresses.</p>
     */
    @NameInMap("ServiceIpList")
    public java.util.List<String> serviceIpList;

    /**
     * <p>The status setting of the listening port.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SetStatus")
    public Integer setStatus;

    public static UpdateHoneypotProbeBindRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHoneypotProbeBindRequest self = new UpdateHoneypotProbeBindRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHoneypotProbeBindRequest setBindId(String bindId) {
        this.bindId = bindId;
        return this;
    }
    public String getBindId() {
        return this.bindId;
    }

    public UpdateHoneypotProbeBindRequest setBindPortList(java.util.List<UpdateHoneypotProbeBindRequestBindPortList> bindPortList) {
        this.bindPortList = bindPortList;
        return this;
    }
    public java.util.List<UpdateHoneypotProbeBindRequestBindPortList> getBindPortList() {
        return this.bindPortList;
    }

    public UpdateHoneypotProbeBindRequest setBindType(String bindType) {
        this.bindType = bindType;
        return this;
    }
    public String getBindType() {
        return this.bindType;
    }

    public UpdateHoneypotProbeBindRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public UpdateHoneypotProbeBindRequest setHoneypotId(String honeypotId) {
        this.honeypotId = honeypotId;
        return this;
    }
    public String getHoneypotId() {
        return this.honeypotId;
    }

    public UpdateHoneypotProbeBindRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateHoneypotProbeBindRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateHoneypotProbeBindRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public UpdateHoneypotProbeBindRequest setPorts(String ports) {
        this.ports = ports;
        return this;
    }
    public String getPorts() {
        return this.ports;
    }

    public UpdateHoneypotProbeBindRequest setProbeId(String probeId) {
        this.probeId = probeId;
        return this;
    }
    public String getProbeId() {
        return this.probeId;
    }

    public UpdateHoneypotProbeBindRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public UpdateHoneypotProbeBindRequest setServiceIpList(java.util.List<String> serviceIpList) {
        this.serviceIpList = serviceIpList;
        return this;
    }
    public java.util.List<String> getServiceIpList() {
        return this.serviceIpList;
    }

    public UpdateHoneypotProbeBindRequest setSetStatus(Integer setStatus) {
        this.setStatus = setStatus;
        return this;
    }
    public Integer getSetStatus() {
        return this.setStatus;
    }

    public static class UpdateHoneypotProbeBindRequestBindPortList extends TeaModel {
        /**
         * <p>Specifies whether the port is bound. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("BindPort")
        public Boolean bindPort;

        /**
         * <p>The end listening port of the probe.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("EndPort")
        public Integer endPort;

        /**
         * <p>Specifies whether the port is fixed. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No.</li>
         * <li><strong>1</strong>: Yes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Fixed")
        public Boolean fixed;

        /**
         * <p>The unique identifier of the bound port.</p>
         * 
         * <strong>example:</strong>
         * <p>3183</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The protocol type. Valid values:</p>
         * <ul>
         * <li><strong>tcp</strong></li>
         * <li><strong>udp</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>tcp</p>
         */
        @NameInMap("Proto")
        public String proto;

        /**
         * <p>The start listening port of the probe.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("StartPort")
        public Integer startPort;

        /**
         * <p>The destination port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("TargetPort")
        public Integer targetPort;

        public static UpdateHoneypotProbeBindRequestBindPortList build(java.util.Map<String, ?> map) throws Exception {
            UpdateHoneypotProbeBindRequestBindPortList self = new UpdateHoneypotProbeBindRequestBindPortList();
            return TeaModel.build(map, self);
        }

        public UpdateHoneypotProbeBindRequestBindPortList setBindPort(Boolean bindPort) {
            this.bindPort = bindPort;
            return this;
        }
        public Boolean getBindPort() {
            return this.bindPort;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setEndPort(Integer endPort) {
            this.endPort = endPort;
            return this;
        }
        public Integer getEndPort() {
            return this.endPort;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setFixed(Boolean fixed) {
            this.fixed = fixed;
            return this;
        }
        public Boolean getFixed() {
            return this.fixed;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setProto(String proto) {
            this.proto = proto;
            return this;
        }
        public String getProto() {
            return this.proto;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setStartPort(Integer startPort) {
            this.startPort = startPort;
            return this;
        }
        public Integer getStartPort() {
            return this.startPort;
        }

        public UpdateHoneypotProbeBindRequestBindPortList setTargetPort(Integer targetPort) {
            this.targetPort = targetPort;
            return this;
        }
        public Integer getTargetPort() {
            return this.targetPort;
        }

    }

}
