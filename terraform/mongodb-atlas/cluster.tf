# __generated__ by Terraform
# Please review these resources and move them into your main configuration files.

# __generated__ by Terraform from "6b2161741983897e377d962f-EPAM"
resource "mongodbatlas_advanced_cluster" "epam" {
  accept_data_risks_and_force_replica_set_reconfig = null
  adaptive_capacity                                = null
  advanced_configuration = {
    change_stream_options_pre_and_post_images_expire_after_seconds = -1
    custom_openssl_cipher_config_tls12                             = []
    custom_openssl_cipher_config_tls13                             = []
    javascript_enabled                                             = true
    minimum_enabled_tls_protocol                                   = "TLS1_2"
    no_table_scan                                                  = false
    oplog_min_retention_hours                                      = 0
    oplog_size_mb                                                  = 0
    sample_refresh_interval_bi_connector                           = 0
    sample_size_bi_connector                                       = 0
    tls_cipher_config_mode                                         = "DEFAULT"
    transaction_lifetime_limit_seconds                             = 0
  }
  backup_enabled = false
  bi_connector_config = {
    enabled         = false
    read_preference = "secondary"
  }
  cluster_type                         = "REPLICASET"
  database_edition                     = null
  encryption_at_rest_provider          = "NONE"
  global_cluster_self_managed_sharding = false
  labels                               = null
  mongo_db_major_version               = "8.0"
  name                                 = "EPAM"
  paused                               = false
  pinned_fcv                           = null
  pit_enabled                          = false
  project_id                           = var.atlas_project_id
  redact_client_log_data               = false
  replication_specs = [
    {
      region_configs = [
        {
          backing_provider_name = "AWS"
          electable_specs = {
            disk_size_gb  = 0.5
            instance_size = "M0"
          }
          priority      = 7
          provider_name = "TENANT"
          region_name   = "US_EAST_1"
        },
      ]
      zone_name = "Zone 1"
    },
  ]
  retain_backups_enabled                                 = null
  root_cert_type                                         = "ISRGROOTX1"
  tags                                                   = null
  termination_protection_enabled                         = false
  timeouts                                               = null
  use_aws_time_based_snapshot_copy_for_fast_initial_sync = false
  use_effective_fields                                   = null
  version_release_system                                 = "LTS"

  lifecycle {
    prevent_destroy = true
  }

}
