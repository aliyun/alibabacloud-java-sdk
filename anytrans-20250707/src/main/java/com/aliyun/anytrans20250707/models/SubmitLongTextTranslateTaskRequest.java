// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.anytrans20250707.models;

import com.aliyun.tea.*;

public class SubmitLongTextTranslateTaskRequest extends TeaModel {
    /**
     * <p>The extended parameters that control the translation feature.</p>
     */
    @NameInMap("ext")
    public SubmitLongTextTranslateTaskRequestExt ext;

    /**
     * <p>The translation format.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("format")
    public String format;

    /**
     * <p>The translation model.</p>
     * 
     * <strong>example:</strong>
     * <p>mt-flash</p>
     */
    @NameInMap("scene")
    public String scene;

    /**
     * <p>The source language.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("sourceLanguage")
    public String sourceLanguage;

    /**
     * <p>The target language.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("targetLanguage")
    public String targetLanguage;

    /**
     * <p>The long text to be translated.</p>
     * 
     * <strong>example:</strong>
     * <p>Let me ask about the gates of Zen, where countless seekers strive, yet often grow old in vain. Grinding bricks to make mirrors, gathering snow for food, how many youths have been led astray? A hair swallowing the great sea, a mustard seed holding Mount Sumeru, the golden-headed Buddha smiles. Upon enlightenment, one transcends the Ten Stages and Three Vehicles, and halts the Four Births and Six Realms. Who hears the cuckoo&quot;s call heralding the spring dawn before the Cliff of Absolute Thought, under the Shadeless Tree? The path to Caoxi is treacherous, the clouds over Jiuling are deep, and here the voices of old friends fade away. On a thousand-foot icy cliff, the five-petaled lotus blooms; in the ancient hall, curtains hang and incense curls. At that time, seeing through the source and stream, one beholds the Three Jewels of the Dragon King.\n    This lyric is titled &quot;Su Wu Man&quot;. The story goes that our Buddha Tathagata, having taken leave of the Jade Emperor, returned to the Thunderclap Monastery. There he saw the three thousand Buddhas, five hundred Arhats, eight Vajras, and boundless Bodhisattvas, each holding banners, canopies, and rare celestial flowers, arrayed in the immortal realm of Spirit Mountain to welcome him beneath the twin sala trees. Tathagata halted his auspicious cloud and addressed the assembly: &quot;With profound wisdom, I have manifested throughout the Three Realms. The fundamental nature is ultimately quiescent and extinct. Like the aspect of empty space, it possesses nothing at all. I have subdued the unruly monkey, an event unknown to many. This marks the beginning of birth and death, and the dharma aspect is thus.&quot; Having spoken, he emitted the light of relics, filling the sky with forty-two white rainbows connecting north and south. Seeing this, the multitude bowed in reverence. Shortly after, gathering auspicious clouds and mist, he ascended the supreme lotus throne and sat with dignity. The three thousand Buddhas, five hundred Arhats, eight Vajras, and four Bodhisattvas approached with joined palms, paid their respects, and asked, &quot;Who was it that caused havoc in Heaven and disrupted the Peach Banquet?&quot; Tathagata replied, &quot;That fellow is a demon monkey born on the Mountain of Flowers and Fruit. His crimes are monstrous and beyond description. All the heavenly generals and deities could not subdue him, even when Erlang captured him. When the Supreme Lord refined him with fire, he remained unharmed. When I arrived, he was showing off his might and spirit among the thunder generals. I halted the hostilities and asked his origin. He claimed to possess divine powers and the ability to transform, and to ride the Cloud Somersault, traveling a hundred and eight thousand miles in a single leap. I made a wager with him that he could not escape my palm. I caught him, transformed my fingers into the Five Elements Mountain, and sealed him there. The Jade Emperor threw open the golden palaces, invited me to sit in the seat of honor, and held the Peace of Heaven Banquet to thank me before I took my leave and returned.&quot;\n    The assembly rejoiced at his words and praised him highly. After giving thanks, they dispersed to their respective duties, each attending to their own affairs and sharing in the joy of pure innocence. Truly it was:\n    Auspicious mist fills Tianzhu, rainbow light embraces the World-Honored One. In the West, he is called the foremost, the gate of the Formless Dharma King! Often seen are dark apes offering fruit, and deer holding flowers in their mouths; blue luan birds dance, and colorful phoenixes sing; spiritual turtles offer longevity, and immortal cranes gather lingzhi. Peacefully enjoying the pure land and Jeta Grove, partaking of the dharma realm of the Dragon Palace. Flowers bloom daily, fruits ripen at all times; practicing stillness to return to truth, meditating to attain right fruition. Neither arising nor ceasing, neither increasing nor decreasing. Ethereal mist and clouds come and go, untouched by cold and heat, uncounting the years.\n    A poem says:\n    Coming and going freely at ease, without terror and without sorrow. In the realm of ultimate bliss, all is open and vast; in the great cosmos, there are no seasons.\n    One day, while the Buddha was residing at the Great Thunderclap Monastery on Spirit Mountain, he summoned the Buddhas, Arhats, Jietis, Bodhisattvas, Vajras, monks, and nuns, saying, &quot;Since subduing the unruly monkey and pacifying Heaven, I have not kept track of the years here, but I reckon half a millennium has passed in the mortal realm. Today is the full moon of the first month of autumn. I have a treasure basin filled with a hundred kinds of flowers and a thousand varieties of rare fruits. Let us share this &quot;Ullambana Banquet&quot; together, what do you say?&quot; The multitude joyfully joined their palms, circumambulated the Buddha three times, and acknowledged his decree. Tathagata then had Ananda carry away the flowers and fruits from the treasure basin, and Kasyapa distribute them to the assembly, who were deeply grateful. Each offered a poem to express their thanks.\n    The poem on Fortune says:\n    Fortune&quot;s holy light shines before the revered nature, fortune gathers deep and far, ever enduring. Boundless fortune lasts as long as the earth, fortunate ties celebrate and connect with heaven. The field of fortune is widely sown and flourishes year by year, the sea of fortune is vast and deep, firm age after age. Fortune fills the universe with abundant blessings, fortune increases boundlessly, forever complete.\n    The poem on Emolument says:\n    Emolument heavy as mountains, colorful phoenixes sing; emolument follows the peaceful times, viewing the evening star. Emolument adds ten thousand measures, the body remains healthy; emolument enjoys a thousand bells, and peace prevails. Emolument and salary equal to heaven remain forever firm, emolument and fame like the sea grow ever clearer. Thoughts of emolument extend far, earning much reverence; emolument and nobility are boundless, bringing glory to ten thousand nations.\n    The poem on Longevity says:\n    The Star of Longevity offers colors before the Tathagata, the realm of longevity&quot;s radiance opens from this day. Longevity fruits fill the platter, generating auspicious mist; longevity flowers freshly picked adorn the lotus throne. Longevity poems are elegant and wonderfully pure, longevity tunes are played with beautiful skill. Lifespan extends to match the sun and moon, longevity like mountains and seas is ever more serene.\n    After the Bodhisattvas finished offering their poems, they requested the Tathagata to clearly reveal the fundamental truth and explain the source and stream. The Tathagata slightly opened his benevolent mouth, expounded the great dharma, and proclaimed the right fruition, speaking of the wondrous scriptures of the Three Vehicles and the solemnity of the Five Aggregates. Heavenly dragons circled around, and a rain of flowers fell in profusion. Truly it was: &quot;The Zen mind brightly illuminates the moon in a thousand rivers; the true nature encompasses the sky of ten thousand miles.&quot; After finishing his discourse, the Tathagata addressed the assembly: &quot;I observe the four great continents, where the good and evil of sentient beings vary by region. In the Eastern Continent of Superior Body, people revere heaven and earth, with clear minds and calm spirits. In the Northern Continent of Kuru, though they love life, it is merely to make a living; their nature is simple and their emotions flow naturally, without much wrongdoing. In our Western Continent of Cattle-Gift, people are neither greedy nor murderous, nurturing their qi and hiding their spirits; though there are no supreme immortals, everyone enjoys a long life. But in the Southern Continent of Jambudvipa, people are greedy, lustful, and delight in disaster; they kill and fight endlessly, making it truly a fierce field of sharp tongues and an evil sea of right and wrong. I now have the true scriptures of the Three Treasuries, which can persuade people to do good.&quot;\n    Hearing this, the Bodhisattvas joined their palms in refuge and asked the Buddha, &quot;What are the true scriptures of the Three Treasuries that the Tathagata possesses?&quot; The Tathagata replied, &quot;I have one treasury of dharma, discussing heaven; one treasury of treatises, discussing earth; and one treasury of scriptures, delivering ghosts. The Three Treasuries comprise thirty-five collections, totaling fifteen thousand one hundred and forty-four scrolls. They are the path to cultivating truth and the gate to ultimate goodness. I wish to send them to the Eastern Land, but I cannot bear that the sentient beings there are foolish, slandering the true words, failing to understand the essence of my dharma gate, and neglecting the orthodox yoga. How can I find someone with magical powers to go to the Eastern Land and seek a devout believer, instructing him to endure the hardships of a thousand mountains and cross ten thousand rivers to come here and obtain the true scriptures, to be passed down forever in the Eastern Land and persuade its sentient beings? This would be a blessing as great as a mountain and a good fortune as deep as the sea. Who is willing to make this journey?&quot; At that moment, the Bodhisattva Guanyin approached the lotus throne, circumambulated the Buddha three times, and said, &quot;Though your disciple lacks talent, I am willing to go to the Eastern Land to find a scripture seeker.&quot; The multitude looked up and saw the Bodhisattva:\n    Perfect in the four virtues, her wisdom fills her golden body. Pearls and jade hang from her necklaces, fragrant rings bind her bright treasures. Her dark hair is cleverly piled in a coiling dragon style, her embroidered ribbons flutter like colorful phoenix feathers. A jade clasp and a plain silk robe are shrouded in auspicious light; a brocade skirt and golden tassels are greeted by propitious mist. Her brows are like the new moon, her eyes like twin stars. Her face bears a natural joy, her red lips a touch of crimson. Her pure vase overflows with sweet dew year after year, the weeping willow she holds stays green age after age. She resolves the eight tribulations, delivers the multitudes, and shows great compassion: thus she guards the great mountain, dwells in the Southern Sea, seeks the cries of the suffering, and answers ten thousand prayers, revered by a thousand sages. Her orchid heart delights in purple bamboo, her nature loves fragrant vines. She is the merciful lord of Mount Luojia, the living Guanyin of the Tide Sound Cave.\n    Seeing her, the Tathagata was greatly pleased and said, &quot;No one else can go; it must be the venerable Guanyin, with her vast magical powers, who can undertake this.&quot; The Bodhisattva asked, &quot;What instructions does the Buddha have for your disciple&quot;s journey to the Eastern Land?&quot; The Tathagata replied, &quot;On this journey, you must survey the route. You are not to travel through the high heavens, but must go half in clouds and half in mist. Observe the mountains and rivers, carefully note the distances, and instruct the scripture seeker. But fearing the devout believer may find the journey difficult, I will give you five treasures.&quot; He then ordered Ananda and Kasyapa to bring out a &quot;Brocade Cassock&quot; and a &quot;Nine-Ringed Tin Staff&quot;, and said to the Bodhisattva, &quot;This cassock and staff are for the personal use of the scripture seeker. If he is determined to come here, wearing my cassock will free him from the cycle of reincarnation, and holding my staff will protect him from poison and harm.&quot;\n    The Bodhisattva bowed and accepted them. The Tathagata then took out three fillets and handed them to the Bodhisattva, saying, &quot;These treasures are called &quot;Tightening Fillets&quot;. Though there are three of the same kind, they are used differently. I have three spells: &quot;Gold, Tight, and Prohibit&quot;. If you encounter demons of great magical power on the road, you must persuade them to reform and become disciples of the scripture seeker. If they refuse to obey, place this fillet on their head, and it will naturally take root in their flesh. Recite the corresponding spell, and their eyes will swell, their heads will ache, and their skulls will split, forcing them to enter my gate.&quot;\n    Hearing this, the Bodhisattva eagerly bowed and took her leave, summoning Hui&quot;an to accompany her. Hui&quot;an wielded a solid iron staff weighing a thousand pounds, serving as a mighty demon-subduing warrior at the Bodhisattva&quot;s side. The Bodhisattva wrapped the brocade cassock in a bundle and had him carry it on his back. Concealing the golden fillets and holding the tin staff, she went straight down Spirit Mountain. This journey would lead to: The Buddha&quot;s disciple returning to fulfill his original vow, and the Golden Cicada Elder wrapping the sandalwood.\n    At the foot of the mountain, the Great Immortal of the Golden Summit at the Jade Truth Temple met them at the gate and invited the Bodhisattva for tea. The Bodhisattva dared not linger long and said to the Great Immortal, &quot;I have received the Buddha&quot;s decree to go to the Eastern Land to find a scripture seeker.&quot; The Great Immortal asked, &quot;When will the scripture seeker arrive?&quot; The Bodhisattva replied, &quot;It is not certain, perhaps in two or three years.&quot; Taking her leave, she traveled half in clouds and half in mist, estimating the distance. A poem testifies to this: &quot;Seeking each other across ten thousand miles without a word, who says that gaining one&quot;s will is hard? If seeking others is always like this, how could it be by chance in my life? There is a way to pass on the teachings, but without faith, it is transmitted in vain. I am willing to pour out my heart to find a kindred spirit, I trust there must be destiny ahead.&quot;\n    As the master and disciple walked, they suddenly saw three thousand miles of weak water, marking the boundary of the Flowing Sand River. The Bodhisattva said:\n    &quot;Disciple, this place is hard to cross. The scripture seeker has a mortal body; how can he cross it?&quot; Hui&quot;an asked, &quot;Master, how wide is the river?&quot; The Bodhisattva halted her cloud and looked, seeing:\n    It connects to the sandy deserts in the east and reaches the foreign lands in the west; it extends to Wuge in the south and Tartary in the north. It spans eight hundred miles across and stretches ten million miles in depth. The water churns like the earth turning over, the waves roll like mountains hunching their backs. Vast and boundless, desolate and hazy, the roaring flood is heard ten miles away. Immortal rafts cannot reach here, lotus leaves cannot float. Withered grass and setting sun flow along the winding banks, yellow clouds and shadows darken the long embankments. Where can merchants come and go? When have fishermen ever rested here? No wild geese land on the flat sands, only gibbons cry on the distant shores. Only the red smartweed flowers know the scenery, and the delicate fragrance of white duckweed lingers.\n    As the Bodhisattva was observing, a loud splash was heard in the river, and a demon leaped out of the waves, looking extremely hideous. He was:\n    Neither green nor black, a gloomy complexion; neither tall nor short, a barefoot, sinewy body. His eyes flashed like twin lamps at the bottom of a stove; his mouth was forked like a butcher&quot;s fire pot. His tusks propped up like sword blades, his red hair wild and unkempt. His roar was like thunder, his running feet like a rolling wind.\n    The monster wielded a precious staff, rushed ashore to grab the Bodhisattva, but was blocked by Hui&quot;an&quot;s solid iron staff, who shouted, &quot;Halt!&quot; The monster raised his staff to meet the blow. The two fought by the Flowing Sand River. This fierce battle was truly astonishing:\n    Muzha&quot;s solid iron staff, the Dharma protector displaying divine power; the monster&quot;s demon-subduing staff, striving to play the hero. Twin silver pythons danced by the river, a pair of divine spirits clashed on the shore. One displayed his skills to guard the Flowing Sand, the other exerted his strength to protect Guanyin and achieve great merit. One leaped through the waves, the other spewed mist and clouds. Leaping through the waves darkened the universe, spewing mist and clouds dimmed the sun and moon. That demon-subduing staff was like a white tiger leaving the mountain; this solid iron staff was like a yellow dragon lying in the path. One struck forward, parting the grass to seek snakes; the other threw it open, diving like a hawk through the pines. They fought until all was dark and stars shone brightly; mist rose and the world grew hazy. One had long dwelled in the weak water and was fierce; the other had just left Spirit Mountain for his first great deed.\n    They fought back and forth for dozens of rounds without a victor. The monster parried the iron staff and asked, &quot;Where are you from, monk, to dare fight me?&quot; Muzha replied, &quot;I am the second crown prince of the Pagoda-Bearing Heavenly King, Muzha Hui&quot;an, now protecting my master on the way to the Eastern Land to find a scripture seeker. What monster are you to boldly block our path?&quot; The monster then realized and said, &quot;I remember you practicing with the Southern Sea Guanyin in the Purple Bamboo Grove, why are you here?&quot; Muzha shouted, &quot;Isn&quot;t my master on the bank?&quot;\n    Hearing this, the monster repeatedly agreed, put away his staff, and let Muzha lead him to see Guanyin. He bowed his head and pleaded, &quot;Bodhisattva, forgive my sins and let me explain. I am not a demon, I was the Curtain-Lifting General serving the imperial carriage in the Lingxiao Palace. Because I accidentally broke a glass cup at the Peach Banquet, the Jade Emperor had me beaten eight hundred times and banished to the mortal realm, transforming me into this appearance. He also ordered a flying sword to pierce my chest and ribs over a hundred times every seven days before returning, hence my suffering. With no other choice, enduring hunger and cold, I emerge from the waves every two or three days to find a traveler to eat. I did not expect to ignorantly offend the Great Merciful Bodhisattva today.&quot; The Bodhisattva said, &quot;You sinned in Heaven, and having been banished, you now take lives, which is truly adding crime to crime. I have received the Buddha&quot;s decree to go to the Eastern Land to find a scripture seeker. Why not enter my gate, take refuge in good fruition, and become a disciple of the scripture seeker, going to the Western Heaven to seek the scriptures? I will ensure the flying sword does not pierce you. When the time comes, your merit will absolve your sins and restore your original post, what do you say?&quot;\n    The monster said, &quot;I am willing to take refuge in the right fruition.&quot; He stepped forward and said, &quot;Bodhisattva, I have eaten countless people here. Several scripture seekers passed by, and I ate them all. The heads of those I ate were thrown into the Flowing Sand and sank to the bottom (this water cannot even float a goose feather), except for the skulls of nine scripture seekers, which floated on the surface and would not sink. Thinking them strange, I strung them together and played with them in my spare time. If I go now, I fear the scripture seeker will not reach here, wouldn&quot;t that ruin my future?&quot; The Bodhisattva said, &quot;How could he not arrive? You can hang the skulls under your head and wait for the scripture seeker; they will have their use.&quot; The monster said, &quot;Since it is so, I am willing to follow your teachings.&quot; The Bodhisattva then touched his head and gave him precepts, pointing to the sand as his surname, so he took the surname Sha, and gave him the dharma name Sha Wujing. Having entered the monastic order, he escorted the Bodhisattva across the river, cleansed his heart and mind, no longer taking lives, and waited exclusively for the scripture seeker.\n    Taking her leave of him, the Bodhisattva and Muzha headed straight for the Eastern Land. After traveling for a long time, they saw another high mountain shrouded in evil mist, preventing them from ascending on foot. Just as they were about to ride the cloud over the mountain, a fierce wind arose, and another demon flashed forward. He looked even more ferocious:\n    His lips hung like lotus pods, his ears like palm-leaf fans revealing golden eyes. His tusks were sharp as steel files, his long mouth opened like a fire pot. A golden helmet tightly tied with cheek straps, a silk sash binding his armor of shed snake scales. He wielded a nine-toothed rake like a dragon&quot;s claw, and carried a curved bow like ten moons at his waist. His majestic aura bullied the Grand Duke of Jupiter, his proud spirit oppressed the heavenly gods. He charged forward, regardless of good or bad, aiming his rake at the Bodhisattva, but was blocked by Muzha, who shouted loudly, &quot;You reckless monster, show some respect! Take my staff!&quot; The demon said, &quot;This monk doesn&quot;t know life from death! Take my rake!&quot; The two fought at the foot of the mountain, clashing and striking, gambling on victory or defeat. It was truly a good fight:\n    The demon was fierce, Hui&quot;an was mighty. The iron staff struck at the heart, the rake met it face-on. Dust and earth flew, darkening heaven and earth; sand and stones scattered, startling ghosts and gods. The nine-toothed rake shone brightly, its twin rings clanging; the single staff was dark and long, flying in both hands. One was the Heavenly King&quot;s crown prince, the other the marshal&quot;s spirit. One served as a Dharma protector in Putuo, the other was a demon in a cave. In this encounter they vied for supremacy, unknown who would lose and who would win.\n    Just as they were fighting fiercely, Guanyin, from mid-air, threw down a lotus flower to separate the rake and staff. The monster was startled and asked, &quot;Where are you from, monk, to dare use this &quot;flower before the eyes&quot; to trick me?&quot; Muzha said, &quot;You blind, mortal creature! I am the disciple of the Southern Sea Bodhisattva. This is the lotus flower thrown by my master, and you don&quot;t even recognize it!&quot; The demon asked, &quot;The Southern Sea Bodhisattva, is it the Guanyin who sweeps away the three disasters and saves from the eight tribulations?&quot; Muzha replied, &quot;Who else could it be?&quot; The monster dropped his rake, bowed his head, and said, &quot;Brother, where is the Bodhisattva? Please trouble yourself to introduce me.&quot; Muzha looked up and pointed, &quot;Isn&quot;t she there?&quot; The monster kowtowed upwards and shouted loudly, &quot;Bodhisattva, forgive my sins! Forgive my sins!&quot;\n    Guanyin lowered her cloud and came forward to ask, &quot;Where did you become a spirit, wild boar, or from where did you come to cause trouble, old pig, to dare block my way here?&quot; The demon said, &quot;I am neither a wild boar nor an old pig. I was originally Marshal Tianpeng of the Heavenly River. Because I was drunk and teased Chang&quot;e, the Jade Emperor had me beaten two thousand times and banished to the mortal dust. My true spirit sought to take over a body, but I took the wrong path and was born from a sow&quot;s womb, resulting in this appearance. I bit the sow to death, killed the herd of pigs, and occupied this mountain to eat people and pass the days. I did not expect to meet the Bodhisattva; I earnestly beg for your salvation.&quot; The Bodhisattva asked, &quot;What is the name of this mountain?&quot; The monster replied, &quot;It is called Fuling Mountain. There is a cave in the mountain called Yunzhan Cave. There was originally a Second Sister Luan in the cave.\n    Seeing I had some martial arts, she made me the head of the household, also called &quot;son-in-law living with the wife&quot;s family&quot;. Within a year, she died, leaving all the cave&quot;s property for my use. Having been here for a long time without a proper means of support...&quot; The Bodhisattva said, &quot;The ancients say, &quot;If you want a future, do not do things that ruin your future.&quot; You broke the laws of the upper realm, and now you still harbor a fierce heart, taking lives and creating evil, isn&quot;t that inviting double punishment?&quot; The demon said, &quot;Future! Future! If I follow you, you&quot;d have me drink the wind! As the saying goes, &quot;Follow the official law and be beaten to death, follow the Buddha&quot;s law and starve to death.&quot; Go away! Go away! It&quot;s better to catch a traveler and eat a greasy meal! Who cares about double, triple, a thousand, or ten thousand sins!&quot; The Bodhisattva said, &quot;&quot;If a person has good wishes, Heaven will surely grant them.&quot; If you are willing to take refuge in the right fruition, you will naturally have a place to sustain yourself. The world has five grains, which can relieve hunger; why eat people to pass the days?\n    Hearing this, the monster seemed to awaken from a dream and said to the Bodhisattva, &quot;I wish to follow the right path, but &quot;having sinned against Heaven, there is nowhere to pray&quot;!&quot; The Bodhisattva said, &quot;I have received the Buddha&quot;s decree to go to the Eastern Land to find a scripture seeker. You can become his disciple and make a trip to the Western Heaven, using your merit to atone for your sins, and I guarantee you will escape this disaster.&quot; The demon readily agreed, &quot;I am willing to follow! I am willing to follow!&quot; The Bodhisattva then touched his head and gave him precepts, pointing to his body as his surname, so he took the surname Zhu, and gave him the dharma name Zhu Wuneng. Thus he accepted the decree and returned to the truth, keeping a vegetarian diet and abstaining from the five pungent spices and three forbidden meats, waiting exclusively for the scripture seeker.\n    The Bodhisattva and Muzha took their leave of Wuneng and traveled half in clouds and mist. As they were walking, they saw a white jade dragon calling out in the air. The Bodhisattva approached and asked, &quot;What dragon are you, suffering punishment here?&quot; The dragon said, &quot;I am the son of Ao Run, the Dragon King of the Western Sea. Because I accidentally set fire to the bright pearl in the palace, my father reported me to the Heavenly Court for unfilial behavior. The Jade Emperor had me hung in the air and beaten three hundred times, and I will be executed soon. I beg the Bodhisattva to save me.&quot;\n    Hearing this, Guanyin and Muzha rushed into the Southern Heavenly Gate. They were met by the two Celestial Masters Qiu and Zhang, who asked, &quot;Where are you going?&quot; The Bodhisattva said, &quot;This poor monk wishes to see the Jade Emperor.&quot; The two Celestial Masters quickly reported to the throne. The Jade Emperor descended the hall to welcome her. The Bodhisattva stepped forward, paid her respects, and said, &quot;This poor monk has received the Buddha&quot;s decree to go to the Eastern Land to find a scripture seeker. On the road, I encountered a sinful dragon hung in the air, and I specially come to request that his life be spared and given to me, to serve as a mount for the scripture seeker.&quot; The Jade Emperor, hearing this, immediately issued a decree of pardon, ordering heavenly generals to release him and give him to the Bodhisattva. The Bodhisattva gave thanks and left. The little dragon kowtowed to thank her for saving his life and agreed to obey the Bodhisattva&quot;s commands. The Bodhisattva sent him into a deep ravine to wait for the scripture seeker, to transform into a white horse and go to the West to earn merit. The little dragon accepted the decree and hid himself.\n    Leading Muzha past this mountain, the Bodhisattva hurried towards the Eastern Land. Before long, they suddenly saw ten thousand rays of golden light and a thousand streaks of auspicious mist. Muzha said, &quot;Master, the place emitting light is the Five Elements Mountain: I see the Tathagata&quot;s &quot;sealing talisman&quot; there.&quot; The Bodhisattva said, &quot;That is indeed the Great Sage Equal to Heaven who disrupted the Peach Banquet and caused havoc in Heaven, now sealed here.&quot; Muzha said, &quot;Exactly, exactly.&quot; The master and disciple climbed the mountain to look at the talisman, which bore the six-character true mantra &quot;Om Mani Padme Hum&quot;. After reading it, the Bodhisattva sighed deeply and composed a poem. The poem says:\n    Alas, the demon monkey did not serve the public good, in those years he arrogantly played the hero. He deceitfully disrupted the Peach Banquet, and boldly trespassed into the Tushita Palace. Invincible in an army of a hundred thousand, his might reached the nine heavens. Since being trapped by our Buddha Tathagata, when will he stretch out and display his merit again!\n    As the master and disciple were talking, they startled the Great Sage. The Great Sage shouted from the base of the mountain:\n    &quot;Who is on the mountain reciting poetry and exposing my shortcomings?&quot; Hearing this, the Bodhisattva went straight down the mountain to find him. She saw that beneath the cliff, the local earth god, mountain god, and the heavenly generals guarding the Great Sage all came to bow and welcome the Bodhisattva, leading her to the Great Sage. Looking at him, he was originally pressed inside a stone box, able to speak but unable to move. The Bodhisattva said, &quot;Sun, do you recognize me?&quot; The Great Sage opened his fiery eyes and golden pupils, nodded, and shouted, &quot;How could I not recognize you? You are the Great Merciful and Compassionate Namo Guanyin Bodhisattva of Mount Luojia, Putuo, Southern Sea, who saves from suffering and disaster. Thank you for your care! Thank you for your care! I have spent days here like years, and not a single acquaintance has come to see me. Where have you come from?&quot; The Bodhisattva said, &quot;I have received the Buddha&quot;s decree to go to the Eastern Land to find a scripture seeker. Passing by here, I specially stopped to see you.&quot; The Great Sage said, &quot;The Tathagata tricked me and pressed me under this mountain for over five hundred years. I cannot break free; I earnestly beg the Bodhisattva to show me some convenience and save me, old Sun!&quot; The Bodhisattva said, &quot;Your sins are deep. If I save you, I fear you will cause trouble again. That would not be good.&quot; The Great Sage said, &quot;I already know repentance. I only wish for your great compassion to point out a path; I am willing to cultivate.&quot; Truly it is:\n    When a thought arises in the human heart, Heaven and Earth all know it. If good and evil have no retribution, the universe must be biased.\n    Hearing these words, the Bodhisattva was filled with joy and said to the Great Sage, &quot;The scripture says, &quot;If one speaks good words, they will be answered a thousand miles away; if one speaks evil words, they will be opposed a thousand miles away.&quot; Since you have this heart, when I reach the Great Tang Empire in the Eastern Land and find a scripture seeker, I will have him save you. You can become his disciple, uphold the teachings, and enter my Buddhist gate. Cultivate the right fruition again, how about it?&quot; The Great Sage repeatedly said, &quot;I am willing to go! I am willing to go!&quot; The Bodhisattva said, &quot;Since you have good fruition, I will give you a dharma name.&quot; The Great Sage said, &quot;I already have a name, called Sun Wukong.&quot; The Bodhisattva was pleased and said, &quot;I have already converted two others before you, and they are of the &quot;Wu&quot; generation. You are also &quot;Wu&quot;, which matches them perfectly, very good, very good. There is no need for further instructions, I am leaving.&quot; Thus the Great Sage saw his nature and clarified his mind to return to Buddhism, while the Bodhisattva kept her attention on visiting the divine spirits.\n    Leaving this place with Muzha, they traveled straight east and arrived at the Great Tang Empire of Chang&quot;an in less than a day. Gathering the mist and clouds, the master and disciple transformed into two scabby wandering monks and entered the city of Chang&quot;an, unaware that it had grown late. Walking past the main market street, they saw a local earth temple and went straight in, startling the earth god and terrifying the ghost soldiers. Knowing it was the Bodhisattva, they kowtowed and welcomed her. The earth god quickly ran to report to the City God, the local deities, and all the temple gods in Chang&quot;an, who all came to pay respects, saying, &quot;Bodhisattva, forgive our sin of receiving you late.&quot; The Bodhisattva said, &quot;You must not leak any news. I have received the Buddha&quot;s decree to specially come here to seek a scripture seeker. I will borrow your temple to stay for a few days, and once I find the true monk, I will return.&quot; The gods all returned to their places, driving the earth god to stay temporarily in the City God Temple, while the master and disciple hid their true forms.\n    After all, it is unknown who the scripture seeker will be; let us listen to the next chapter.\nTable of Contents Appendix: Chen Guangrui Meets Disaster on His Way to Office, Monk Jiangliu Takes Revenge and Repays His Roots\n    The story tells that the great city of Chang&quot;an in Shaanxi was the capital of successive emperors. Since the Zhou, Qin, and Han dynasties, the three prefectures were like brocade, and eight rivers flowed around the city, truly a land of famous sights. At that time, Emperor Taizong of the Great Tang had ascended the throne, changed the era name to Zhenguan, and had ruled for thirteen years, in the year of Jisi. The world was at peace, tribute came from all eight directions, and the four seas submitted. Suddenly one day, Taizong sat on the throne, gathered the civil and military officials, and after the court ceremony, Chancellor Wei Zheng stepped forward and memorialized: &quot;Today the world is at peace and all directions are tranquil. We should follow the ancient laws, open the examination grounds, recruit worthy scholars, and promote talents to aid in governance.&quot; Taizong said:\n    &quot;What the wise minister proposes is reasonable.&quot; He then issued a proclamation to recruit the worthy, published throughout the world: In all prefectures and counties, regardless of military or civilian, any scholar who is well-read, clear in meaning, and proficient in the three sessions, should go to Chang&quot;an for the examination.\n    When this proclamation reached Haizhou, there was a man named Chen E, courtesy name Guangrui. Seeing the proclamation, he immediately went home and said to his mother, Madam Zhang, &quot;The court has issued a yellow proclamation to open the southern examination to select talents. Your son wishes to go and take the exam. If I can obtain an official position, it will bring honor to our parents, glory to my wife and children, and shine upon our family gate; this is my ambition. I specially report this to my mother before leaving.&quot; Madam Zhang said, &quot;My son is a scholar, &quot;learning in youth and acting in adulthood&quot;, it is right that you do so. But on your way to the exam, you must be careful. Once you become an official, come back early.&quot; Guangrui then ordered his servant to pack his luggage, bid farewell to his mother, and hurried on his journey. Arriving in Chang&quot;an just as the examination grounds were open, Guangrui entered the exam. After passing, he took the imperial examination on three policies, and the Tang Emperor personally awarded him the title of Principal Graduate with his imperial brush, granting him three days of riding a horse through the streets. Unexpectedly, as he rode past the gate of Chancellor Yin Kaishan, the Chancellor had a daughter named Wenjiao, also known as Mantangjiao, who was unmarried and was currently throwing an embroidered ball from a high colorful tower to choose a husband. Happening to pass below the tower, the young lady saw Guangrui&quot;s outstanding talent and knew he was the new Principal Graduate. She was extremely pleased and threw the embroidered ball, which perfectly hit Guangrui&quot;s black gauze cap. Suddenly, a band of flutes and fine music played, and a dozen maids and concubines ran down the tower, held the horse&quot;s head, and welcomed the Principal Graduate into the Chancellor&quot;s mansion for the wedding. The Chancellor and his wife immediately came out to the hall, called the master of ceremonies to praise the rites, and married the young lady to Guangrui. They bowed to Heaven and Earth, bowed to each other, and then bowed to the parents-in-law. The Chancellor ordered a banquet to be prepared, and they drank joyfully all night.\n    The two held hands and entered the orchid chamber together. The next day at the fifth watch, Taizong sat in the Golden Chariot Hall, and the civil and military officials approached the court. Taizong asked,</p>
     */
    @NameInMap("text")
    public String text;

    /**
     * <p>The ID of the Model Studio workspace used for the current request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>llm-kqtrcpdee4xm29xx</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static SubmitLongTextTranslateTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitLongTextTranslateTaskRequest self = new SubmitLongTextTranslateTaskRequest();
        return TeaModel.build(map, self);
    }

    public SubmitLongTextTranslateTaskRequest setExt(SubmitLongTextTranslateTaskRequestExt ext) {
        this.ext = ext;
        return this;
    }
    public SubmitLongTextTranslateTaskRequestExt getExt() {
        return this.ext;
    }

    public SubmitLongTextTranslateTaskRequest setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

    public SubmitLongTextTranslateTaskRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public SubmitLongTextTranslateTaskRequest setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public SubmitLongTextTranslateTaskRequest setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public SubmitLongTextTranslateTaskRequest setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

    public SubmitLongTextTranslateTaskRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class SubmitLongTextTranslateTaskRequestExtConfig extends TeaModel {
        /**
         * <p>Specifies whether to skip the content moderation check. To skip the check, you must complete the process of disabling content moderation before calling this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("skipCsiCheck")
        public Boolean skipCsiCheck;

        public static SubmitLongTextTranslateTaskRequestExtConfig build(java.util.Map<String, ?> map) throws Exception {
            SubmitLongTextTranslateTaskRequestExtConfig self = new SubmitLongTextTranslateTaskRequestExtConfig();
            return TeaModel.build(map, self);
        }

        public SubmitLongTextTranslateTaskRequestExtConfig setSkipCsiCheck(Boolean skipCsiCheck) {
            this.skipCsiCheck = skipCsiCheck;
            return this;
        }
        public Boolean getSkipCsiCheck() {
            return this.skipCsiCheck;
        }

    }

    public static class SubmitLongTextTranslateTaskRequestExtExamples extends TeaModel {
        /**
         * <p>The source text.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello</p>
         */
        @NameInMap("src")
        public String src;

        /**
         * <p>The target text.</p>
         * 
         * <strong>example:</strong>
         * <p>hello</p>
         */
        @NameInMap("tgt")
        public String tgt;

        public static SubmitLongTextTranslateTaskRequestExtExamples build(java.util.Map<String, ?> map) throws Exception {
            SubmitLongTextTranslateTaskRequestExtExamples self = new SubmitLongTextTranslateTaskRequestExtExamples();
            return TeaModel.build(map, self);
        }

        public SubmitLongTextTranslateTaskRequestExtExamples setSrc(String src) {
            this.src = src;
            return this;
        }
        public String getSrc() {
            return this.src;
        }

        public SubmitLongTextTranslateTaskRequestExtExamples setTgt(String tgt) {
            this.tgt = tgt;
            return this;
        }
        public String getTgt() {
            return this.tgt;
        }

    }

    public static class SubmitLongTextTranslateTaskRequestExtTerminologies extends TeaModel {
        /**
         * <p>The source text.</p>
         * 
         * <strong>example:</strong>
         * <p>Machine learning</p>
         */
        @NameInMap("src")
        public String src;

        /**
         * <p>The translated text after intervention.</p>
         * 
         * <strong>example:</strong>
         * <p>ML</p>
         */
        @NameInMap("tgt")
        public String tgt;

        public static SubmitLongTextTranslateTaskRequestExtTerminologies build(java.util.Map<String, ?> map) throws Exception {
            SubmitLongTextTranslateTaskRequestExtTerminologies self = new SubmitLongTextTranslateTaskRequestExtTerminologies();
            return TeaModel.build(map, self);
        }

        public SubmitLongTextTranslateTaskRequestExtTerminologies setSrc(String src) {
            this.src = src;
            return this;
        }
        public String getSrc() {
            return this.src;
        }

        public SubmitLongTextTranslateTaskRequestExtTerminologies setTgt(String tgt) {
            this.tgt = tgt;
            return this;
        }
        public String getTgt() {
            return this.tgt;
        }

    }

    public static class SubmitLongTextTranslateTaskRequestExtTextTransform extends TeaModel {
        /**
         * <p>Specifies whether to convert all translated text to lowercase.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("toLower")
        public Boolean toLower;

        /**
         * <p>Specifies whether to capitalize the first letter of each word in the translated text.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("toTitle")
        public Boolean toTitle;

        /**
         * <p>Specifies whether to convert all translated text to uppercase.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("toUpper")
        public Boolean toUpper;

        public static SubmitLongTextTranslateTaskRequestExtTextTransform build(java.util.Map<String, ?> map) throws Exception {
            SubmitLongTextTranslateTaskRequestExtTextTransform self = new SubmitLongTextTranslateTaskRequestExtTextTransform();
            return TeaModel.build(map, self);
        }

        public SubmitLongTextTranslateTaskRequestExtTextTransform setToLower(Boolean toLower) {
            this.toLower = toLower;
            return this;
        }
        public Boolean getToLower() {
            return this.toLower;
        }

        public SubmitLongTextTranslateTaskRequestExtTextTransform setToTitle(Boolean toTitle) {
            this.toTitle = toTitle;
            return this;
        }
        public Boolean getToTitle() {
            return this.toTitle;
        }

        public SubmitLongTextTranslateTaskRequestExtTextTransform setToUpper(Boolean toUpper) {
            this.toUpper = toUpper;
            return this;
        }
        public Boolean getToUpper() {
            return this.toUpper;
        }

    }

    public static class SubmitLongTextTranslateTaskRequestExt extends TeaModel {
        /**
         * <p>The translation behavior control.</p>
         */
        @NameInMap("config")
        public SubmitLongTextTranslateTaskRequestExtConfig config;

        /**
         * <p>The domain hint. This is a natural language text in English used to indicate the translation style of the large language model.</p>
         * 
         * <strong>example:</strong>
         * <p>this sentence from an e-commerce product image, please provide a translation that is both highly concise and no more than 1.2 times the length of the original.</p>
         */
        @NameInMap("domainHint")
        public String domainHint;

        /**
         * <p>The list of translation examples.</p>
         */
        @NameInMap("examples")
        public java.util.List<SubmitLongTextTranslateTaskRequestExtExamples> examples;

        /**
         * <p>The extension parameter settings. bizUserId: the user ID at the business level, used to distinguish different business users and achieve user-isolated glossary intervention without mutual interference. bizType: the business scenario type or identity, used to distinguish different scenarios and achieve scenario-isolated glossary intervention without mutual interference.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bizUserld&quot;:&quot;123456&quot;,&quot;bizType&quot;:session&quot;}</p>
         */
        @NameInMap("paramMap")
        public Object paramMap;

        /**
         * <p>The sensitive word dictionary.</p>
         */
        @NameInMap("sensitives")
        public java.util.List<String> sensitives;

        /**
         * <p>The translation terminology dictionary.</p>
         */
        @NameInMap("terminologies")
        public java.util.List<SubmitLongTextTranslateTaskRequestExtTerminologies> terminologies;

        /**
         * <p>The case conversion for the translated text.</p>
         */
        @NameInMap("textTransform")
        public SubmitLongTextTranslateTaskRequestExtTextTransform textTransform;

        /**
         * <p>The user-defined pass-through data. The translation service does not process this data and returns it as is for scenarios such as instrumentation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;traceId&quot;:&quot;trace_123456&quot;}</p>
         */
        @NameInMap("trackingData")
        public String trackingData;

        public static SubmitLongTextTranslateTaskRequestExt build(java.util.Map<String, ?> map) throws Exception {
            SubmitLongTextTranslateTaskRequestExt self = new SubmitLongTextTranslateTaskRequestExt();
            return TeaModel.build(map, self);
        }

        public SubmitLongTextTranslateTaskRequestExt setConfig(SubmitLongTextTranslateTaskRequestExtConfig config) {
            this.config = config;
            return this;
        }
        public SubmitLongTextTranslateTaskRequestExtConfig getConfig() {
            return this.config;
        }

        public SubmitLongTextTranslateTaskRequestExt setDomainHint(String domainHint) {
            this.domainHint = domainHint;
            return this;
        }
        public String getDomainHint() {
            return this.domainHint;
        }

        public SubmitLongTextTranslateTaskRequestExt setExamples(java.util.List<SubmitLongTextTranslateTaskRequestExtExamples> examples) {
            this.examples = examples;
            return this;
        }
        public java.util.List<SubmitLongTextTranslateTaskRequestExtExamples> getExamples() {
            return this.examples;
        }

        public SubmitLongTextTranslateTaskRequestExt setParamMap(Object paramMap) {
            this.paramMap = paramMap;
            return this;
        }
        public Object getParamMap() {
            return this.paramMap;
        }

        public SubmitLongTextTranslateTaskRequestExt setSensitives(java.util.List<String> sensitives) {
            this.sensitives = sensitives;
            return this;
        }
        public java.util.List<String> getSensitives() {
            return this.sensitives;
        }

        public SubmitLongTextTranslateTaskRequestExt setTerminologies(java.util.List<SubmitLongTextTranslateTaskRequestExtTerminologies> terminologies) {
            this.terminologies = terminologies;
            return this;
        }
        public java.util.List<SubmitLongTextTranslateTaskRequestExtTerminologies> getTerminologies() {
            return this.terminologies;
        }

        public SubmitLongTextTranslateTaskRequestExt setTextTransform(SubmitLongTextTranslateTaskRequestExtTextTransform textTransform) {
            this.textTransform = textTransform;
            return this;
        }
        public SubmitLongTextTranslateTaskRequestExtTextTransform getTextTransform() {
            return this.textTransform;
        }

        public SubmitLongTextTranslateTaskRequestExt setTrackingData(String trackingData) {
            this.trackingData = trackingData;
            return this;
        }
        public String getTrackingData() {
            return this.trackingData;
        }

    }

}
