// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class AddManifestEditTemplateRequest extends TeaModel {
    /**
     * <p>The name of the track template group.</p>
     * <ul>
     * <li>Required.</li>
     * <li>The name must be 1 to 128 characters in length and can contain Chinese characters, letters, digits, underscores (_), number signs (#), hyphens (-), and spaces.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>add-multilang-tracks</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;video-hd&quot;,&quot;Type&quot;:&quot;Video&quot;,&quot;Container&quot;:{&quot;Format&quot;:&quot;m3u8&quot;},&quot;Video&quot;:{&quot;Codec&quot;:&quot;H.264&quot;,&quot;Bitrate&quot;:&quot;4000&quot;},&quot;Status&quot;:1}]</p>
     */
    @NameInMap("Templates")
    public String templates;

    public static AddManifestEditTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        AddManifestEditTemplateRequest self = new AddManifestEditTemplateRequest();
        return TeaModel.build(map, self);
    }

    public AddManifestEditTemplateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AddManifestEditTemplateRequest setTemplates(String templates) {
        this.templates = templates;
        return this;
    }
    public String getTemplates() {
        return this.templates;
    }

}
