package krungthai.gm.rcm.adm.manage.service.common;

public class FieldConstants {

    // ****************** Role ******************
    public static final String ROLE_ID = "Role Id";
    public static final String ROLE_CODE = "Role Code";
    public static final String ROLE_NAME = "Role Name";
    public static final String DEFAULT_MENU_ID = "Default Menu Id";
    public static final String ACTIVE = "active";

    // ****************** Permission ******************
    public static final String PERMISSION_ID = "Permission Id";

    // ****************** Role & Permission ******************
    public static final String ROLE_PERMISSION_ID = "Role Permission Id";

    // ****************** Menu ******************
    public static final String MENU_ID = "Menu Id";

    // ****************** User ******************
    public static final String USER = "User";
    public static final String USER_ID = "User Id";
    public static final String USERNAME = "Username";
    public static final String FIRST_NAME_EN = "First Name EN";
    public static final String LAST_NAME_EN = "Last Name EN";
    public static final String FIRST_NAME_TH = "First Name TH";
    public static final String LAST_NAME_TH = "Last Name TH";

    // ****************** Pageable ******************
    public static final String ROW_PER_PAGE = "Row Per Page";
    public static final String CURRENT_PAGE = "Current Page";
    public static final String ORDER_BY = "Order By";
    public static final String ORDER_DIRECTION = "Order Direction";
    public static final String SORT = "Sort";

    // ****************** DTO ******************
    public static final String CONDITION = "Condition";
    public static final String PAGEABLE = "Pageable";
    public static final String ROLE = "Role";
    public static final String PERMISSION = "Permission";

    private FieldConstants() {
        throw new IllegalStateException("FieldConstants class");
    }

}
