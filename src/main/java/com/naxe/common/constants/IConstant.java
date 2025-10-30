package com.naxe.common.constants;

public interface IConstant {

    /* ========================= COMMON ========================= */

    String SLASH = "/";

    String COMMA = ";";

    String PROVIDER_TCB = "TCB";

    /* ========================= JOB ========================= */

    String JOB_ID = "job_id";

    String JOB_NAME_KEY = "job_name";

    String JOB_NAME_VALUE = "GET_FILE_TCB_RECONCILE";

    String START_DATE = "start_date";

    String END_DATE = "end_date";

    String ACTOR_SYSTEM = "system";

    String ACTOR_MANUAL = "manual";

    /* ========================= SFTP ========================= */

    String SFTP = "sftp";

    String SFTP_KEY = "sftp-key";

    String TXT_EXTENSION = ".txt";

    String CSV_EXTENSION = ".csv";

    String ROOT_DIR = ".";

    String PARENT_DIR = "..";

    String ARCHIVE_DIR = "archive";

    /* ========================= DECRYPT GPG ========================= */

    String GPG_EXTENSION = ".gpg";

    String PGP_EXTENSION = ".pgp";

    String ENCRYPTED_DIR = "/encrypted";

    String DECRYPTED_DIR = "/decrypted";

    String PRIVATE_KEY_PATH = "conf/reconcile-pgw-secret.asc";

    String RECONCILE_NAME = "reconcile";

    String RECONCILE_FILE_NAME_REGEX = "^TCB_NEXA_TPAY_[a-zA-Z0-9]+_%s\\.[Cc][Ss][Vv].[Pp][Gg][Pp]$";

    /* ========================= Send mail ========================= */

    String MAP_OBJECT = "data";

    String TEMPLATE_JOB_RUN_SUCCESS = "template/job_run_success.vm";

    String TEMPLATE_JOB_RUN_FAILED = "template/job_run_failed.vm";

    String TEMPLATE_JOB_RUN_SFTP_EMPTY = "template/job_run_sftp_empty.vm";

    String TEMPLATE_JOB_DECRYPT_FILE_FAILED = "template/job_decrypt_file_failed.vm";

    String TEMPLATE_JOB_SAVE_FILE_FAILED = "template/job_save_file_failed.vm";
}
