package org.telegram.ui;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.PulsegramConfig;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

import java.util.ArrayList;

/**
 * Pulsegram: экран «Настройки Pulsegram».
 * Путь: TMessagesProj/src/main/java/org/telegram/ui/PulsegramSettingsActivity.java
 */
public class PulsegramSettingsActivity extends BaseFragment {

    private static final int ID_LOCAL_PREMIUM = 1;
    private static final int ID_VISUAL_STARS = 2;
    private static final int ID_VISUAL_GRAM = 3;
    private static final int ID_HIDE_PHONE = 4;
    private static final int ID_SYNC_PROFILE = 5;
    private static final int ID_VISUAL_ANON = 6;
    private static final int ID_VISUAL_NFT_USERNAMES = 7;

    private static final int ID_GHOST = 20;
    private static final int ID_ANTI_DELETE = 21;
    private static final int ID_EDIT_HISTORY = 22;
    private static final int ID_COPY_IDS = 23;
    private static final int ID_NO_SPONSORED = 24;
    private static final int ID_FORWARD_NO_QUOTE = 25;

    private UniversalRecyclerView listView;

    @Override
    public boolean onFragmentCreate() {
        PulsegramConfig.loadConfig();
        return super.onFragmentCreate();
    }

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle("Настройки Pulsegram");
        actionBar.setAllowOverlayTitle(true);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        fragmentView = new FrameLayout(context);
        fragmentView.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));
        FrameLayout frameLayout = (FrameLayout) fragmentView;

        listView = new UniversalRecyclerView(this, this::fillItems, this::onClick, null);
        frameLayout.addView(listView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.TOP | Gravity.LEFT));
        return fragmentView;
    }

    private void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader("Визуальные функции (только у вас на экране)"));
        items.add(UItem.asButtonCheck(ID_LOCAL_PREMIUM, "Локальный Premium", "Визуальные премиум-функции только на вашем устройстве")
            .setChecked(PulsegramConfig.localPremium).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_VISUAL_STARS, "Визуальные звёзды", "Показывать свой баланс звёзд на вашем экране")
            .setChecked(PulsegramConfig.visualStars).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_VISUAL_GRAM, "Визуальный баланс TON", "Только локально, на сервер не отправляется")
            .setChecked(PulsegramConfig.visualGramBalance).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_HIDE_PHONE, "Скрыть номер телефона", "В боковом меню и настройках")
            .setChecked(PulsegramConfig.hidePhoneNumber).setMultiline(true));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader("Профиль Pulsegram (видят другие пользователи Pulsegram)"));
        items.add(UItem.asButtonCheck(ID_SYNC_PROFILE, "Показывать мой профиль Pulsegram", "Другие пользователи Pulsegram увидят ваш номер +888, NFT и бейджи")
            .setChecked(PulsegramConfig.syncMyVisualProfile).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_VISUAL_ANON, "Номер +888 Pulsegram", "Отображается только внутри Pulsegram, с меткой клиента")
            .setChecked(PulsegramConfig.visualAnonNumber).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_VISUAL_NFT_USERNAMES, "NFT-юзернеймы Pulsegram", "Отображаются только внутри Pulsegram, с меткой клиента")
            .setChecked(PulsegramConfig.visualNftUsernames).setMultiline(true));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader("Кастомные функции"));
        items.add(UItem.asButtonCheck(ID_GHOST, "Режим призрака", "Не отправлять «печатает», не отмечать прочитанным, скрывать онлайн")
            .setChecked(PulsegramConfig.ghostMode).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_ANTI_DELETE, "Анти-удаление", "Сохранять удалённые сообщения с пометкой «Удалено»")
            .setChecked(PulsegramConfig.antiDelete).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_EDIT_HISTORY, "История правок", "Хранить старые версии отредактированных сообщений")
            .setChecked(PulsegramConfig.editHistory).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_COPY_IDS, "Копирование ID", "Быстрое копирование User ID, Chat ID, Message ID")
            .setChecked(PulsegramConfig.copyIds).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_NO_SPONSORED, "Скрывать рекламу", "Убирать рекламные сообщения в каналах")
            .setChecked(PulsegramConfig.noSponsored).setMultiline(true));
        items.add(UItem.asButtonCheck(ID_FORWARD_NO_QUOTE, "Пересылка без автора", "Пересылать в один тап без цитирования")
            .setChecked(PulsegramConfig.forwardNoQuote).setMultiline(true));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader("Правила Pulsegram"));
        items.add(UItem.asShadow(
            "Визуальные функции Pulsegram работают только внутри клиента и не являются настоящими данными Telegram. "
                + "Запрещено использовать их для обмана людей и мошенничества: выдавать визуальный баланс, номера, NFT или бейджи "
                + "за настоящие, вымогать деньги или подарки. Если в аккаунте будет замечен скам, доступ к Pulsegram "
                + "для этого аккаунта будет заблокирован."));
    }

    private void onClick(UItem item, View view, int position, float x, float y) {
        final boolean value = !item.checked;
        item.checked = value;
        switch (item.id) {
            case ID_LOCAL_PREMIUM: PulsegramConfig.localPremium = value; break;
            case ID_VISUAL_STARS: PulsegramConfig.visualStars = value; break;
            case ID_VISUAL_GRAM: PulsegramConfig.visualGramBalance = value; break;
            case ID_HIDE_PHONE: PulsegramConfig.hidePhoneNumber = value; break;
            case ID_SYNC_PROFILE: PulsegramConfig.syncMyVisualProfile = value; break;
            case ID_VISUAL_ANON: PulsegramConfig.visualAnonNumber = value; break;
            case ID_VISUAL_NFT_USERNAMES: PulsegramConfig.visualNftUsernames = value; break;
            case ID_GHOST: PulsegramConfig.ghostMode = value; break;
            case ID_ANTI_DELETE: PulsegramConfig.antiDelete = value; break;
            case ID_EDIT_HISTORY: PulsegramConfig.editHistory = value; break;
            case ID_COPY_IDS: PulsegramConfig.copyIds = value; break;
            case ID_NO_SPONSORED: PulsegramConfig.noSponsored = value; break;
            case ID_FORWARD_NO_QUOTE: PulsegramConfig.forwardNoQuote = value; break;
            default: return;
        }
        PulsegramConfig.saveConfig();
        listView.adapter.update(true);
    }
    }
