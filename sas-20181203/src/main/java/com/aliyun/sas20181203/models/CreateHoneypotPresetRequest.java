// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateHoneypotPresetRequest extends TeaModel {
    /**
     * <p>The name of the honeypot image.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>webmin</p>
     */
    @NameInMap("HoneypotImageName")
    public String honeypotImageName;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The custom parameters of the honeypot template, formatted as a JSON string. The string includes the following fields:</p>
     * <ul>
     * <li><strong>portrait_option</strong>: Social tracing</li>
     * <li><strong>burp</strong>: Burp countermeasures</li>
     * <li><strong>trojan_git</strong>: Git countermeasures</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;burp&quot;:&quot;close&quot;,&quot;trojan_git&quot;:&quot;close&quot;,&quot;portrait_option&quot;:&quot;true&quot;}</p>
     */
    @NameInMap("Meta")
    public String meta;

    /**
     * <p>The unique ID of the honeypot management node.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListHoneypotNode~~">ListHoneypotNode</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9373fe59-74d5-4505-bb24-c85352fb****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The custom name of the honeypot template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WebMin-online</p>
     */
    @NameInMap("PresetName")
    public String presetName;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateHoneypotPresetRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateHoneypotPresetRequest self = new CreateHoneypotPresetRequest();
        return TeaModel.build(map, self);
    }

    public CreateHoneypotPresetRequest setHoneypotImageName(String honeypotImageName) {
        this.honeypotImageName = honeypotImageName;
        return this;
    }
    public String getHoneypotImageName() {
        return this.honeypotImageName;
    }

    public CreateHoneypotPresetRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CreateHoneypotPresetRequest setMeta(String meta) {
        this.meta = meta;
        return this;
    }
    public String getMeta() {
        return this.meta;
    }

    public CreateHoneypotPresetRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public CreateHoneypotPresetRequest setPresetName(String presetName) {
        this.presetName = presetName;
        return this;
    }
    public String getPresetName() {
        return this.presetName;
    }

    public CreateHoneypotPresetRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
