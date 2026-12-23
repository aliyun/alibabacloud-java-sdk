// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ImageInsight extends TeaModel {
    /**
     * <p>The short description of the image content.</p>
     * 
     * <strong>example:</strong>
     * <p>An orange tabby cat lying on the living room sofa with sunlight streaming in through the window</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("Caption")
    public String caption;

    /**
     * <p>The image description.</p>
     * 
     * <strong>example:</strong>
     * <p>The image shows a person wearing a dark suit jacket over a white shirt. The background features a gradient from light blue to gray</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The multilingual image information content.</p>
     */
    @NameInMap("MultilingualContent")
    public java.util.Map<String, MultilingualContentEntry> multilingualContent;

    public static ImageInsight build(java.util.Map<String, ?> map) throws Exception {
        ImageInsight self = new ImageInsight();
        return TeaModel.build(map, self);
    }

    public ImageInsight setCaption(String caption) {
        this.caption = caption;
        return this;
    }
    public String getCaption() {
        return this.caption;
    }

    public ImageInsight setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ImageInsight setMultilingualContent(java.util.Map<String, MultilingualContentEntry> multilingualContent) {
        this.multilingualContent = multilingualContent;
        return this;
    }
    public java.util.Map<String, MultilingualContentEntry> getMultilingualContent() {
        return this.multilingualContent;
    }

}
