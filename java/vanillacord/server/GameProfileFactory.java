package vanillacord.server;

import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;

import java.lang.reflect.Constructor;
import java.util.UUID;

final class GameProfileFactory {
    private GameProfileFactory() {}

    static GameProfile createProfile(UUID id, String name, Multimap<String, Property> properties) throws ReflectiveOperationException {
        Constructor<GameProfile> constructor;
        try {
            constructor = GameProfile.class.getConstructor(UUID.class, String.class, PropertyMap.class);
        } catch (NoSuchMethodException e) {
            GameProfile profile = new GameProfile(id, name);
            profile.getProperties().putAll(properties);
            return profile;
        }

        PropertyMap map = PropertyMap.class.getConstructor(Multimap.class).newInstance(properties);
        return constructor.newInstance(id, name, map);
    }
}
